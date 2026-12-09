// default package

import android.app.Activity;
import android.app.Dialog;
import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.graphics.drawable.IconCompat;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class uga implements mc9, oj9, f59 {
    public static uga f;
    public static final String[] h = {"Connection", "Upgrade"};
    public static final String[] n = {"Upgrade", "websocket"};
    public static final String[] r = {"Sec-WebSocket-Version", "13"};
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public uga(File file) {
        this.a = (byte) 8;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        HashMap hashMap2 = new HashMap();
        this.d = hashMap2;
        long[] jArr = new long[1];
        this.e = jArr;
        this.b = file;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
        hashMap.putAll(X(bufferedReader));
        lo6 lo6Var = (lo6) hashMap.get("content-type");
        String str = lo6Var == null ? null : (String) lo6Var.b.get("boundary");
        if (str != null) {
            int length = str.length() + 2;
            ko6 ko6Var = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                if (readLine.length() == length && readLine.substring(2).equals(str)) {
                    if (ko6Var != null) {
                        ko6Var.d = (jArr[0] - length) - 2;
                        arrayList.add(ko6Var);
                        lo6 lo6Var2 = (lo6) ko6Var.a.get("content-location");
                        hashMap2.put(lo6Var2 == null ? null : lo6Var2.a, ko6Var);
                    }
                    ko6Var = new ko6();
                    ko6Var.b = (File) this.b;
                    ko6Var.a.putAll(X(bufferedReader));
                    ko6Var.c = jArr[0];
                }
            }
            if (ko6Var != null && ko6Var.c != 0 && ko6Var.d != 0) {
                arrayList.add(ko6Var);
                lo6 lo6Var3 = (lo6) ko6Var.a.get("content-location");
                hashMap2.put(lo6Var3 != null ? lo6Var3.a : null, ko6Var);
            }
        }
        bufferedReader.close();
    }

    public static synchronized uga E() {
        uga ugaVar;
        synchronized (uga.class) {
            ugaVar = f;
            if (ugaVar == null) {
                ugaVar = new uga((byte) 0);
                f = ugaVar;
            }
        }
        return ugaVar;
    }

    public static void Y(long j, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            hashMap.remove(arrayList.get(i));
        }
    }

    public static void c(String str, String str2, HashMap hashMap) {
        lo6 lo6Var = new lo6();
        String[] split = str2.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                int indexOf = trim.indexOf(61);
                if (i == 0 || indexOf < 0) {
                    lo6Var.a = trim;
                } else {
                    String trim2 = trim.substring(0, indexOf).trim();
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (trim3.length() >= 2 && trim3.charAt(0) == '\"' && trim3.charAt(trim3.length() - 1) == '\"') {
                        trim3 = lu2.m(1, 1, trim3);
                    }
                    lo6Var.b.put(trim2, trim3);
                }
            }
        }
        hashMap.put(str.trim().toLowerCase(), lo6Var);
    }

    public final float A() {
        n7 n7Var = ((mwc) this.e).Y;
        if (n7Var == null) {
            return -1.0f;
        }
        if (n7Var.getLayout() != null) {
            return n7Var.getLayout().getHeight();
        }
        return 0.0f;
    }

    public final zx3 B() {
        ChatActivityEnterView chatActivityEnterView = ((mwc) this.e).b.a;
        long j = chatActivityEnterView.n7;
        if (j == 0) {
            return null;
        }
        if (chatActivityEnterView.P6 != j) {
            chatActivityEnterView.P6 = j;
            TLRPC.TL_availableEffect Z0 = xi7.s1(chatActivityEnterView.R).Z0(chatActivityEnterView.n7);
            chatActivityEnterView.Q6 = Z0 != null ? dy3.g(Z0.emoticon) : null;
        }
        return chatActivityEnterView.Q6;
    }

    public final boolean C(RectF rectF, boolean z) {
        char c;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        mwc mwcVar = (mwc) this.e;
        if (mwcVar.L != null) {
            ChatActivityEnterView chatActivityEnterView = mwcVar.b.a;
            hva hvaVar = chatActivityEnterView.b2;
            RectF rectF2 = chatActivityEnterView.G4;
            if (hvaVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr3);
                hvaVar.getLocationInWindow(iArr4);
                float f2 = iArr3[0] - iArr4[0];
                float f3 = iArr3[1] - iArr4[1];
                if (z) {
                    rectF.set(f2 + 0.0f, 0.0f, (f2 + chatActivityEnterView.getWidth()) - 0.0f, f3);
                    if (rectF.width() > bm.M(80.0f)) {
                        c = 0;
                    }
                } else {
                    c = 0;
                    float width = (chatActivityEnterView.getWidth() + f2) - bm.M(64.0f);
                    if (chatActivityEnterView.D2 != null && !rectF2.isEmpty() && chatActivityEnterView.D2.getVisibility() == 0) {
                        chatActivityEnterView.D2.getLocationInWindow(new int[2]);
                        width = ((r6[0] - iArr4[0]) + rectF2.left) - bm.M(8.0f);
                    }
                    rectF.set(f2, 0.0f, width, f3);
                    if (rectF.width() <= bm.M(80.0f)) {
                        return false;
                    }
                }
                mwcVar.L.getLocationInWindow(iArr2);
                ((ViewGroup) this.d).getLocationInWindow(iArr);
                rectF.offset(iArr[c] - iArr2[c], iArr[1] - iArr2[1]);
                return true;
            }
        }
        return false;
    }

    public final List D() {
        ArrayList arrayList;
        if (((ArrayList) this.b).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.b)) {
            arrayList = new ArrayList((ArrayList) this.b);
        }
        return arrayList;
    }

    public final float F() {
        kw1 kw1Var = ((mwc) this.e).b.a.E3;
        if (kw1Var == null) {
            return 0.0f;
        }
        if (kw1Var.T8 != null) {
            return kw1Var.d9 * 0.2f;
        }
        return kw1Var.Z8 * (kw1Var.b9 != null ? kw1Var.c9 : 1.0f);
    }

    public final float G() {
        ez1 ez1Var = ((mwc) this.e).b.a.F0;
        return ez1Var != null ? ez1Var.getTextSize() : bm.M(18.0f);
    }

    public final boolean H(Context context) {
        if (((Boolean) this.d) == null) {
            this.d = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!((Boolean) this.c).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.d).booleanValue();
    }

    public final boolean I() {
        kw1 kw1Var = ((mwc) this.e).b.a.E3;
        return kw1Var == null || !kw1Var.z();
    }

    public final boolean J() {
        return DictationAsr.N() && DictationAsr.P().length > 0;
    }

    public final boolean K(Context context) {
        Boolean bool = (Boolean) this.c;
        if (bool == null) {
            bool = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
            this.c = bool;
        }
        if (!bool.booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.c).booleanValue();
    }

    public final void L(int i, String str, HashMap hashMap) {
        String trim = str.trim();
        if (TextUtils.isEmpty(trim)) {
            return;
        }
        if (trim.charAt(0) == '(') {
            Matcher matcher = p7d.A0.matcher(trim);
            int i2 = 0;
            while (true) {
                if (!matcher.find()) {
                    break;
                }
                if (matcher.group(0).indexOf(48) == 40) {
                    i2++;
                } else {
                    i2--;
                    if (i2 == 0) {
                        L(i, trim.substring(1, matcher.start()), hashMap);
                        trim = trim.substring(matcher.end()).trim();
                        if (TextUtils.isEmpty(trim)) {
                            return;
                        }
                    }
                }
            }
            if (i2 != 0) {
                throw new Exception(k10.i("Premature end of parens in ", trim));
            }
        }
        int i3 = 0;
        while (true) {
            String[] strArr = (String[]) this.e;
            if (i3 < strArr.length) {
                String str2 = strArr[i3];
                Locale locale = Locale.US;
                Matcher matcher2 = Pattern.compile("(?x)([a-zA-Z_$][a-zA-Z_$0-9]*)(?:\\[([^\\]]+?)\\])?\\s*" + Pattern.quote(str2) + "(.*)$").matcher(trim);
                if (matcher2.find()) {
                    L(i - 1, matcher2.group(3), hashMap);
                    String group = matcher2.group(2);
                    if (TextUtils.isEmpty(group)) {
                        hashMap.put(matcher2.group(1), "");
                        return;
                    } else {
                        L(i, group, hashMap);
                        return;
                    }
                }
                i3++;
            } else {
                try {
                    Integer.parseInt(trim);
                    return;
                } catch (Exception unused) {
                    Locale locale2 = Locale.US;
                    if (Pattern.compile("(?!if|return|true|false)([a-zA-Z_$][a-zA-Z_$0-9]*)$").matcher(trim).find()) {
                        return;
                    }
                    if (trim.charAt(0) == '\"' && trim.charAt(trim.length() - 1) == '\"') {
                        return;
                    }
                    try {
                        new JSONObject(trim).toString();
                        return;
                    } catch (Exception unused2) {
                        Locale locale3 = Locale.US;
                        Matcher matcher3 = Pattern.compile("([a-zA-Z_$][a-zA-Z_$0-9]*)\\[(.+)\\]$").matcher(trim);
                        if (matcher3.find()) {
                            matcher3.group(1);
                            L(i - 1, matcher3.group(2), hashMap);
                            return;
                        }
                        Matcher matcher4 = Pattern.compile("([a-zA-Z_$][a-zA-Z_$0-9]*)(?:\\.([^(]+)|\\[([^]]+)\\])\\s*(?:\\(+([^()]*)\\))?$").matcher(trim);
                        if (matcher4.find()) {
                            String group2 = matcher4.group(1);
                            String group3 = matcher4.group(2);
                            String group4 = matcher4.group(3);
                            if (TextUtils.isEmpty(group3)) {
                                group3 = group4;
                            }
                            group3.replace("\"", "");
                            String group5 = matcher4.group(4);
                            if (hashMap.get(group2) == null) {
                                ArrayList arrayList = (ArrayList) this.c;
                                Matcher matcher5 = Pattern.compile("(?:var\\s+)?" + Pattern.quote(group2) + "\\s*=\\s*\\{\\s*(((?:[a-zA-Z$0-9]+|\"[a-zA-Z$0-9]+\"|'[a-zA-Z$0-9]+')\\s*:\\s*function\\(.*?\\)\\s*\\{.*?\\}(?:,\\s*)?)*)\\}\\s*;").matcher((String) this.b);
                                String str3 = null;
                                while (true) {
                                    if (!matcher5.find()) {
                                        break;
                                    }
                                    String group6 = matcher5.group();
                                    String group7 = matcher5.group(2);
                                    if (TextUtils.isEmpty(group7)) {
                                        str3 = group7;
                                    } else {
                                        if (!arrayList.contains(group6)) {
                                            arrayList.add(matcher5.group());
                                        }
                                        str3 = group7;
                                    }
                                }
                                Matcher matcher6 = Pattern.compile("((?:[a-zA-Z$0-9]+|\"[a-zA-Z$0-9]+\"|'[a-zA-Z$0-9]+'))\\s*:\\s*function\\(([a-z,]+)\\)\\{([^}]+)\\}").matcher(str3);
                                while (matcher6.find()) {
                                    h(matcher6.group(3), matcher6.group(2).split(","));
                                }
                            }
                            if (group5 != null) {
                                if (trim.charAt(trim.length() - 1) != ')') {
                                    throw new Exception("last char not ')'");
                                }
                                if (group5.length() != 0) {
                                    for (String str4 : group5.split(",")) {
                                        L(i, str4, hashMap);
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        Matcher matcher7 = Pattern.compile("([a-zA-Z_$][a-zA-Z_$0-9]*)\\[(.+)\\]$").matcher(trim);
                        if (matcher7.find()) {
                            hashMap.get(matcher7.group(1));
                            L(i - 1, matcher7.group(2), hashMap);
                            return;
                        }
                        int i4 = 0;
                        while (true) {
                            String[] strArr2 = (String[]) this.d;
                            if (i4 >= strArr2.length) {
                                Locale locale4 = Locale.US;
                                Matcher matcher8 = Pattern.compile("^([a-zA-Z_$][a-zA-Z_$0-9]*)\\(([a-zA-Z0-9_$,]*)\\)$").matcher(trim);
                                if (matcher8.find()) {
                                    v(matcher8.group(1));
                                }
                                throw new Exception("Unsupported JS expression ".concat(trim));
                            }
                            String str5 = strArr2[i4];
                            Locale locale5 = Locale.US;
                            Matcher matcher9 = Pattern.compile("(.+?)" + Pattern.quote(str5) + "(.+)").matcher(trim);
                            if (matcher9.find()) {
                                boolean[] zArr = new boolean[1];
                                int i5 = i - 1;
                                M(matcher9.group(1), hashMap, zArr, i5);
                                if (zArr[0]) {
                                    throw new Exception(bh4.q("Premature left-side return of ", str5, " in ", trim));
                                }
                                M(matcher9.group(2), hashMap, zArr, i5);
                                if (zArr[0]) {
                                    throw new Exception(bh4.q("Premature right-side return of ", str5, " in ", trim));
                                }
                            }
                            i4++;
                        }
                    }
                }
            }
        }
    }

    public final void M(String str, HashMap hashMap, boolean[] zArr, int i) {
        if (i < 0) {
            throw new Exception("recursion limit reached");
        }
        zArr[0] = false;
        String trim = str.trim();
        Matcher matcher = p7d.y0.matcher(trim);
        if (matcher.find()) {
            trim = trim.substring(matcher.group(0).length());
        } else {
            Matcher matcher2 = p7d.z0.matcher(trim);
            if (matcher2.find()) {
                trim = trim.substring(matcher2.group(0).length());
                zArr[0] = true;
            }
        }
        L(i, trim, hashMap);
    }

    public final boolean N() {
        kw1 kw1Var = ((mwc) this.e).b.a.E3;
        if (kw1Var == null) {
            return false;
        }
        if (kw1Var.i9 != null) {
            return true;
        }
        Dialog visibleDialog = kw1Var.getVisibleDialog();
        return visibleDialog != null && visibleDialog.isShowing();
    }

    public final void O(hu4 hu4Var) {
        qs4 qs4Var = hu4Var.c;
        String str = qs4Var.e;
        HashMap hashMap = (HashMap) this.c;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(qs4Var.e, hu4Var);
        if (ut4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + qs4Var);
        }
    }

    public final void P(hu4 hu4Var) {
        HashMap hashMap = (HashMap) this.c;
        qs4 qs4Var = hu4Var.c;
        if (qs4Var.T) {
            ((xt4) this.e).f(qs4Var);
        }
        if (hashMap.get(qs4Var.e) == hu4Var && ((hu4) hashMap.put(qs4Var.e, null)) != null && ut4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + qs4Var);
        }
    }

    public final void Q() {
        long uptimeMillis = SystemClock.uptimeMillis();
        Iterator it = ((LinkedHashMap) this.e).values().iterator();
        while (it.hasNext()) {
            q((long[]) it.next(), uptimeMillis);
        }
        this.e = new LinkedHashMap();
    }

    public final void T(float f2) {
        ChatActivityEnterView chatActivityEnterView = ((mwc) this.e).b.a;
        if (Math.abs(chatActivityEnterView.e6 - f2) >= 0.002f) {
            chatActivityEnterView.e6 = f2;
            if (chatActivityEnterView.D2 == null || Float.isNaN(f2)) {
                return;
            }
            chatActivityEnterView.D2.setAlpha(chatActivityEnterView.g6 * chatActivityEnterView.e6);
        }
    }

    public final void U(float f2, float f3) {
        dwc dwcVar;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        mwc mwcVar = (mwc) this.e;
        c cVar = mwcVar.b;
        dwc dwcVar2 = mwcVar.L;
        boolean z = (dwcVar2 == null || dwcVar2.R) ? false : true;
        if (Float.isNaN(f2) || (dwcVar = mwcVar.L) == null || (mwcVar.c == 0 && !z)) {
            cVar.g(Float.NaN, 0.0f);
            return;
        }
        dwcVar.getLocationInWindow(iArr2);
        ((ViewGroup) this.d).getLocationInWindow(iArr);
        cVar.g((f2 + iArr2[1]) - iArr[1], f3);
    }

    public final void V() {
        mwc mwcVar = (mwc) this.e;
        String trim = mwcVar.n.trim();
        if (trim.isEmpty()) {
            return;
        }
        mf4.b("VoiceLive: field: send " + trim.length() + " chars as text");
        mwcVar.k("field send", true);
        ChatActivityEnterView chatActivityEnterView = mwcVar.b.a;
        int i = ChatActivityEnterView.W7;
        chatActivityEnterView.K2(trim, new xw1(chatActivityEnterView, (byte) 21));
    }

    public final void W(float f2, float f3, float f4, float f5) {
        mwc mwcVar = (mwc) this.e;
        int[] iArr = mwcVar.f0;
        int[] iArr2 = mwcVar.e0;
        n7 n7Var = mwcVar.Y;
        if (n7Var == null || mwcVar.L == null) {
            return;
        }
        int max = Math.max(1, Math.round(f4 - f2));
        int max2 = Math.max(1, Math.round(f5 - f3));
        ViewGroup.LayoutParams layoutParams = n7Var.getLayoutParams();
        if (layoutParams != null && (layoutParams.width != max || layoutParams.height != max2)) {
            layoutParams.width = max;
            layoutParams.height = max2;
            n7Var.setLayoutParams(layoutParams);
        }
        Rect clipBounds = n7Var.getClipBounds();
        if (clipBounds == null || clipBounds.width() != max || clipBounds.height() != max2 || clipBounds.left != 0 || clipBounds.top != 0) {
            n7Var.setClipBounds(new Rect(0, 0, max, max2));
        }
        mwcVar.L.getLocationInWindow(iArr2);
        n7Var.getLocationInWindow(iArr);
        float translationX = iArr[0] - n7Var.getTranslationX();
        float translationY = iArr[1] - n7Var.getTranslationY();
        n7Var.setTranslationX((iArr2[0] + f2) - translationX);
        n7Var.setTranslationY((iArr2[1] + f3) - translationY);
    }

    public final HashMap X(BufferedReader bufferedReader) {
        String str;
        StringBuilder sb;
        HashMap hashMap = new HashMap();
        loop0: while (true) {
            str = null;
            sb = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break loop0;
                }
                long[] jArr = (long[]) this.e;
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                String trim = readLine.trim();
                if (trim.isEmpty()) {
                    break loop0;
                }
                if (str == null || sb == null) {
                    int indexOf = trim.indexOf(58);
                    if (indexOf >= 0) {
                        String trim2 = trim.substring(0, indexOf).trim();
                        String trim3 = trim.substring(indexOf + 1).trim();
                        if (trim3.endsWith(";")) {
                            sb = bh4.r(trim3);
                            str = trim2;
                        } else {
                            c(trim2, trim3, hashMap);
                        }
                    }
                } else {
                    sb.append(trim);
                    if (!trim.endsWith(";")) {
                        break;
                    }
                }
            }
            c(str, sb.toString(), hashMap);
        }
        if (str != null && sb != null) {
            c(str, sb.toString(), hashMap);
        }
        return hashMap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x005f, code lost:
    
        if (r9.d(r0) != r6) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071 A[Catch: all -> 0x008d, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x008d, blocks: (B:25:0x0061, B:29:0x0071), top: B:24:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object Z(hz2 hz2Var) {
        vz9 vz9Var;
        int i;
        xp7 xp7Var;
        Throwable th;
        xp7 xp7Var2;
        uga ugaVar;
        try {
            if (hz2Var instanceof vz9) {
                vz9Var = (vz9) hz2Var;
                int i2 = vz9Var.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    vz9Var.e = i2 - TLObject.FLAG_31;
                    Object obj = vz9Var.c;
                    i = vz9Var.e;
                    whc whcVar = whc.a;
                    c03 c03Var = c03.a;
                    if (i != 0) {
                        f7f.b(obj);
                        if (!(((vr2) this.c).v() instanceof uu5)) {
                            return whcVar;
                        }
                        xp7Var = (xp7) this.b;
                        vz9Var.a = this;
                        vz9Var.b = xp7Var;
                        vz9Var.e = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                bqb.d("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            xp7Var2 = vz9Var.b;
                            ugaVar = vz9Var.a;
                            try {
                                f7f.b(obj);
                                ((vr2) ugaVar.c).B(whcVar);
                                xp7Var2.f(null);
                                return whcVar;
                            } catch (Throwable th2) {
                                th = th2;
                                xp7Var2.f(null);
                                throw th;
                            }
                        }
                        xp7 xp7Var3 = vz9Var.b;
                        uga ugaVar2 = vz9Var.a;
                        f7f.b(obj);
                        xp7Var = xp7Var3;
                        this = ugaVar2;
                    }
                    if (((vr2) this.c).v() instanceof uu5) {
                        xp7Var.f(null);
                        return whcVar;
                    }
                    vz9Var.a = this;
                    vz9Var.b = xp7Var;
                    vz9Var.e = 2;
                    if (this.k(vz9Var) != c03Var) {
                        ugaVar = this;
                        xp7Var2 = xp7Var;
                        ((vr2) ugaVar.c).B(whcVar);
                        xp7Var2.f(null);
                        return whcVar;
                    }
                    return c03Var;
                }
            }
            if (((vr2) this.c).v() instanceof uu5) {
            }
        } catch (Throwable th3) {
            xp7 xp7Var4 = xp7Var;
            th = th3;
            xp7Var2 = xp7Var4;
            xp7Var2.f(null);
            throw th;
        }
        vz9Var = new vz9(this, hz2Var);
        Object obj2 = vz9Var.c;
        i = vz9Var.e;
        whc whcVar2 = whc.a;
        c03 c03Var2 = c03.a;
        if (i != 0) {
        }
    }

    public final void a(fv7 fv7Var) {
        ((ArrayList) this.c).add(fv7Var);
    }

    public final fi0 a0(List list) {
        fi0 fi0Var;
        HashMap hashMap = (HashMap) this.d;
        ArrayList e = e(list);
        if (e.size() < 2) {
            return (fi0) nze.a(e, null);
        }
        Collections.sort(e, new wa((byte) 8));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((fi0) e.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= e.size()) {
                break;
            }
            fi0 fi0Var2 = (fi0) e.get(i3);
            if (i2 == fi0Var2.c) {
                arrayList.add(new Pair(fi0Var2.b, Integer.valueOf(fi0Var2.d)));
                i3++;
            } else if (arrayList.size() == 1) {
                return (fi0) e.get(0);
            }
        }
        fi0 fi0Var3 = (fi0) hashMap.get(arrayList);
        if (fi0Var3 != null) {
            return fi0Var3;
        }
        List subList = e.subList(0, arrayList.size());
        int i4 = 0;
        for (int i5 = 0; i5 < subList.size(); i5++) {
            i4 += ((fi0) subList.get(i5)).d;
        }
        int nextInt = ((Random) this.e).nextInt(i4);
        int i6 = 0;
        while (true) {
            if (i >= subList.size()) {
                fi0Var = (fi0) nze.b(subList);
                break;
            }
            fi0Var = (fi0) subList.get(i);
            i6 += fi0Var.d;
            if (nextInt < i6) {
                break;
            }
            i++;
        }
        hashMap.put(arrayList, fi0Var);
        return fi0Var;
    }

    public final void b(qs4 qs4Var) {
        if (((ArrayList) this.b).contains(qs4Var)) {
            ul4.i(qs4Var, "Fragment already added: ");
            return;
        }
        synchronized (((ArrayList) this.b)) {
            ((ArrayList) this.b).add(qs4Var);
        }
        qs4Var.w = true;
    }

    public final Bundle b0(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.d;
        return bundle != null ? (Bundle) hashMap.put(str, bundle) : (Bundle) hashMap.remove(str);
    }

    public final Object clone() {
        switch (this.a) {
            case 11:
                uga ugaVar = new uga((byte) 11);
                ugaVar.c = new ArrayList((ArrayList) this.c);
                ugaVar.d = new ArrayList((ArrayList) this.d);
                ugaVar.b = (String) this.b;
                ugaVar.e = (String) this.e;
                return ugaVar;
            default:
                return super.clone();
        }
    }

    @Override // oj9
    public final void d() {
        bm.g3(new ij9((kw1) this.b, (Activity) this.c, (iwb) this.d, (pa7) this.e, (byte) 2), 200L);
    }

    public final ArrayList e(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.b;
        Y(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.c;
        Y(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            fi0 fi0Var = (fi0) list.get(i);
            if (!hashMap.containsKey(fi0Var.b) && !hashMap2.containsKey(Integer.valueOf(fi0Var.c))) {
                arrayList.add(fi0Var);
            }
        }
        return arrayList;
    }

    @Override // oj9
    public final void f() {
        bm.g3(new rn1((kw1) this.b, (pa7) this.e, (byte) 8), 200L);
    }

    public final z40 g() {
        n57 n57Var;
        if (!((o0c) this.d).p() && (n57Var = (n57) this.e) != null) {
            p5f.f(((o0c) this.d).b(n57Var.a) != -1);
        }
        return new z40(this);
    }

    @Override // f59
    public final Object get() {
        return new t7d((Executor) ((f59) this.b).get(), (a0a) ((f59) this.c).get(), (xo3) ((kv9) this.d).get(), (a0a) ((f59) this.e).get());
    }

    public final void h(String str, String[] strArr) {
        HashMap hashMap = new HashMap();
        for (String str2 : strArr) {
            hashMap.put(str2, "");
        }
        boolean[] zArr = new boolean[1];
        for (String str3 : str.split(";")) {
            M(str3, hashMap, zArr, 100);
            if (zArr[0]) {
                return;
            }
        }
    }

    public final qm0 i(dwc dwcVar) {
        qm0 qm0Var;
        im0 im0Var;
        ChatActivityEnterView chatActivityEnterView = ((mwc) this.e).b.a;
        int i = ChatActivityEnterView.W7;
        yb2 F0 = chatActivityEnterView.F0();
        sm0 sm0Var = chatActivityEnterView.K1;
        if (sm0Var == null || F0 == null || (qm0Var = F0.r) == null || (im0Var = qm0Var.w) == null) {
            return null;
        }
        return sm0Var.c(dwcVar, im0Var, false);
    }

    @Override // oj9
    public final void j() {
        kw1 kw1Var = (kw1) this.b;
        kw1Var.showDialog(new ys8((e) kw1Var, 3, true));
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        if (r7 != r2) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006b, code lost:
    
        if (r7 == r2) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(hz2 hz2Var) {
        y93 y93Var;
        int i;
        t83 t83Var;
        xa3 xa3Var = (xa3) this.e;
        if (hz2Var instanceof y93) {
            y93Var = (y93) hz2Var;
            int i2 = y93Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                y93Var.d = i2 - TLObject.FLAG_31;
                Object obj = y93Var.b;
                i = y93Var.d;
                if (i != 0) {
                    f7f.b(obj);
                    List list = (List) this.d;
                    c03 c03Var = c03.a;
                    if (list == null || list.isEmpty()) {
                        y93Var.a = this;
                        y93Var.d = 1;
                        obj = xa3Var.h(false, y93Var);
                    } else {
                        ax5 c = xa3Var.c();
                        ba3 ba3Var = new ba3(xa3Var, this, null);
                        y93Var.a = this;
                        y93Var.d = 2;
                        obj = c.c(ba3Var, y93Var);
                    }
                    return c03Var;
                }
                if (i == 1) {
                    this = y93Var.a;
                    f7f.b(obj);
                    t83Var = (t83) obj;
                } else {
                    if (i != 2) {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = y93Var.a;
                    f7f.b(obj);
                    t83Var = (t83) obj;
                }
                ((xa3) this.e).h.G(t83Var);
                return whc.a;
            }
        }
        y93Var = new y93(this, hz2Var);
        Object obj2 = y93Var.b;
        i = y93Var.d;
        if (i != 0) {
        }
        ((xa3) this.e).h.G(t83Var);
        return whc.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f2  */
    @Override // mc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(View view, bd9 bd9Var, boolean z, boolean z2) {
        float f2;
        float f3;
        cd9 cd9Var;
        zc9 k;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        cd9 cd9Var2;
        zc9 k2;
        float f8;
        int i2;
        float f9;
        float f10 = 0.0f;
        switch (this.a) {
            case 13:
                kw1 kw1Var = (kw1) this.b;
                rg0 L6 = kw1Var.L6(((pa7) this.c).f1(), true);
                if (L6 instanceof vd2) {
                    cd9 cd9Var3 = ((vd2) L6).N;
                    zc9 k3 = cd9Var3.k(bd9Var);
                    if (k3 == null) {
                        f5 = 0.0f;
                        f2 = f10;
                        f3 = f5;
                        kw1Var.wb(L6, (pa7) this.c, (nc9) this.d, view, f2, f3, bd9Var, false, (bd9Var == null && bd9Var.a) ? true : z, z2, false);
                        ((kq8) this.e).b(false);
                        break;
                    } else {
                        f10 = cd9Var3.b + k3.w + (k3.z / 2.0f);
                        f4 = cd9Var3.c + k3.x;
                        i = k3.A;
                    }
                } else if (!(L6 instanceof pm1) || (k = (cd9Var = ((pm1) L6).E0).k(bd9Var)) == null) {
                    f2 = 0.0f;
                    f3 = 0.0f;
                    kw1Var.wb(L6, (pa7) this.c, (nc9) this.d, view, f2, f3, bd9Var, false, (bd9Var == null && bd9Var.a) ? true : z, z2, false);
                    ((kq8) this.e).b(false);
                } else {
                    f10 = cd9Var.b + k.w + (k.z / 2.0f);
                    f4 = cd9Var.c + k.x;
                    i = k.A;
                }
                f5 = (i / 2.0f) + f4;
                f2 = f10;
                f3 = f5;
                kw1Var.wb(L6, (pa7) this.c, (nc9) this.d, view, f2, f3, bd9Var, false, (bd9Var == null && bd9Var.a) ? true : z, z2, false);
                ((kq8) this.e).b(false);
                break;
            default:
                kw1 kw1Var2 = (kw1) this.b;
                rg0 L62 = kw1Var2.L6(((pa7) this.c).f1(), true);
                if (L62 instanceof vd2) {
                    cd9 cd9Var4 = ((vd2) L62).N;
                    zc9 k4 = cd9Var4.k(bd9Var);
                    if (k4 == null) {
                        f9 = 0.0f;
                        f6 = f10;
                        f7 = f9;
                        kw1Var2.wb(L62, (pa7) this.c, (nc9) this.d, view, f6, f7, bd9Var, false, (bd9Var == null && bd9Var.a) ? true : z, z2, false);
                        ((z1c) this.e).b(false);
                        break;
                    } else {
                        f10 = cd9Var4.b + k4.w + (k4.z / 2.0f);
                        f8 = cd9Var4.c + k4.x;
                        i2 = k4.A;
                    }
                } else if (!(L62 instanceof pm1) || (k2 = (cd9Var2 = ((pm1) L62).E0).k(bd9Var)) == null) {
                    f6 = 0.0f;
                    f7 = 0.0f;
                    kw1Var2.wb(L62, (pa7) this.c, (nc9) this.d, view, f6, f7, bd9Var, false, (bd9Var == null && bd9Var.a) ? true : z, z2, false);
                    ((z1c) this.e).b(false);
                } else {
                    f10 = cd9Var2.b + k2.w + (k2.z / 2.0f);
                    f8 = cd9Var2.c + k2.x;
                    i2 = k2.A;
                }
                f9 = (i2 / 2.0f) + f8;
                f6 = f10;
                f7 = f9;
                kw1Var2.wb(L62, (pa7) this.c, (nc9) this.d, view, f6, f7, bd9Var, false, (bd9Var == null && bd9Var.a) ? true : z, z2, false);
                ((z1c) this.e).b(false);
                break;
        }
    }

    @Override // mc9
    public final boolean n() {
        byte b = this.a;
        return true;
    }

    @Override // mc9
    public final boolean o() {
        byte b = this.a;
        return false;
    }

    public final void q(long[] jArr, long j) {
        if (j - jArr[3] >= 2000) {
            HashSet hashSet = (HashSet) this.c;
            StringBuilder sb = new StringBuilder();
            byte b = 0;
            sb.append(jArr[0]);
            sb.append(":");
            sb.append(jArr[1]);
            if (hashSet.add(sb.toString())) {
                te teVar = (te) this.d;
                long j2 = jArr[0];
                int i = (int) jArr[1];
                long j3 = jArr[3];
                int i2 = teVar.b;
                TLRPC.Chat M0 = xi7.s1(i2).M0(Long.valueOf(-j2));
                rd4 rd4Var = new rd4(j2, (M0 == null || M0.min) ? 0L : M0.access_hash, i, "list_view", null, "chat_list", null, od4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j3) / 1000)), Utilities.b.nextLong());
                rd4Var.i = Integer.valueOf((int) (j - j3));
                String i3 = od4.i(i2);
                if (i3 != null) {
                    od4.e.postRunnable(new hd4(i3, rd4Var, b));
                }
            }
        }
    }

    @Override // mc9
    public final void r(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
        byte b = this.a;
    }

    @Override // mc9
    public final void s() {
        byte b = this.a;
    }

    @Override // mc9
    public final boolean t() {
        byte b = this.a;
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                return ((so4) this.e).toString();
            default:
                return super.toString();
        }
    }

    public final void u(qv7 qv7Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.c).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.c).size());
            ArrayList arrayList2 = (ArrayList) this.c;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                fv7 fv7Var = (fv7) obj;
                IconCompat a = fv7Var.a();
                boolean z = fv7Var.d;
                Bundle bundle2 = fv7Var.a;
                Notification.Action.Builder a2 = bw7.a(a != null ? yye.a(a, null) : null, fv7Var.h, fv7Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    cw7.a(a2, z);
                }
                if (i2 >= 31) {
                    dw7.a(a2, false);
                }
                aw7.a(a2, bundle3);
                wh9[] wh9VarArr = fv7Var.c;
                if (wh9VarArr != null) {
                    for (RemoteInput remoteInput : wh9.a(wh9VarArr)) {
                        aw7.b(a2, remoteInput);
                    }
                }
                arrayList.add(aw7.c(a2));
            }
            bundle.putParcelableArrayList("actions", arrayList);
        }
        if (!((ArrayList) this.d).isEmpty()) {
            ArrayList arrayList3 = (ArrayList) this.d;
            bundle.putParcelableArray("pages", (Parcelable[]) arrayList3.toArray(new Notification[arrayList3.size()]));
        }
        String str = (String) this.b;
        if (str != null) {
            bundle.putString("dismissalId", str);
        }
        String str2 = (String) this.e;
        if (str2 != null) {
            bundle.putString("bridgeTag", str2);
        }
        Bundle bundle4 = qv7Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            qv7Var.v = bundle4;
        }
        bundle4.putBundle("android.wearable.EXTENSIONS", bundle);
    }

    public final String v(String str) {
        ArrayList arrayList = (ArrayList) this.c;
        try {
            String quote = Pattern.quote(str);
            Locale locale = Locale.US;
            Matcher matcher = Pattern.compile("(?x)(?:function\\s+" + quote + "|[{;,]\\s*" + quote + "\\s*=\\s*function|var\\s+" + quote + "\\s*=\\s*function)\\s*\\(([^)]*)\\)\\s*\\{([^}]+)\\}").matcher((String) this.b);
            if (matcher.find()) {
                String group = matcher.group();
                if (!arrayList.contains(group)) {
                    arrayList.add(group + ";");
                }
                h(matcher.group(2), matcher.group(1).split(","));
            }
        } catch (Exception e) {
            arrayList.clear();
            mf4.g(e, true);
        }
        return TextUtils.join("", arrayList);
    }

    public final qs4 w(String str) {
        hu4 hu4Var = (hu4) ((HashMap) this.c).get(str);
        if (hu4Var != null) {
            return hu4Var.c;
        }
        return null;
    }

    public final qs4 x(String str) {
        for (hu4 hu4Var : ((HashMap) this.c).values()) {
            if (hu4Var != null) {
                qs4 qs4Var = hu4Var.c;
                if (!str.equals(qs4Var.e)) {
                    qs4Var = qs4Var.M.c.x(str);
                }
                if (qs4Var != null) {
                    return qs4Var;
                }
            }
        }
        return null;
    }

    public final ArrayList y() {
        ArrayList arrayList = new ArrayList();
        for (hu4 hu4Var : ((HashMap) this.c).values()) {
            if (hu4Var != null) {
                arrayList.add(hu4Var);
            }
        }
        return arrayList;
    }

    public final ArrayList z() {
        ArrayList arrayList = new ArrayList();
        for (hu4 hu4Var : ((HashMap) this.c).values()) {
            if (hu4Var != null) {
                arrayList.add(hu4Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    private final void R() {
    }

    private final void S() {
    }

    public /* synthetic */ uga(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public /* synthetic */ uga(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public uga(b03 b03Var, ua3 ua3Var, tj1 tj1Var) {
        this.a = (byte) 15;
        this.b = b03Var;
        this.c = tj1Var;
        this.d = a5e.a(ConnectionsManager.DEFAULT_DATACENTER_ID, null, 6);
        this.e = new fid((byte) 6);
        v06 v06Var = (v06) b03Var.c().get(dl5.c);
        if (v06Var != null) {
            v06Var.invokeOnCompletion(new cp7(ua3Var, this, (byte) 1));
        }
    }

    public /* synthetic */ uga(byte b, boolean z) {
        this.a = b;
    }

    public uga(String str, String str2, String str3, boolean z) {
        this.a = (byte) 1;
        this.b = str;
        this.c = str2;
        this.d = str3;
        URI.create((z ? "wss" : "ws") + "://" + str2 + str3);
    }

    public uga(q93 q93Var, w93 w93Var, d68 d68Var) {
        this.a = (byte) 12;
        this.c = q93Var;
        this.d = w93Var;
        this.e = d68Var;
    }

    public uga(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                Random random = new Random();
                this.d = new HashMap();
                this.e = random;
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            case 6:
                this.b = new ArrayList();
                this.c = new HashMap();
                this.d = new HashMap();
                break;
            case 9:
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.d = new ArrayList();
                this.e = new ArrayList();
                break;
            case 11:
                this.c = new ArrayList();
                this.d = new ArrayList();
                break;
            default:
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = new ArrayDeque();
                break;
        }
    }

    public uga(String str) {
        this.a = (byte) 19;
        this.c = new ArrayList();
        this.d = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
        this.e = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
        this.b = str;
    }

    public uga(ur4 ur4Var) {
        this.a = (byte) 2;
        this.b = ur4Var;
        this.c = null;
        this.d = o0c.a;
        this.e = null;
    }

    public uga(mh9 mh9Var, bq7 bq7Var, kt4 kt4Var, bq7 bq7Var2) {
        Object obj;
        this.a = (byte) 10;
        if (mh9Var != null) {
            obj = cu5.q(mh9Var);
        } else {
            au5 au5Var = cu5.b;
            obj = mh9.e;
        }
        this.b = obj;
        this.c = bq7Var;
        this.d = kt4Var;
        this.e = bq7Var2;
    }

    public uga(hu3 hu3Var, HashSet hashSet, te teVar) {
        this.a = (byte) 5;
        this.e = new LinkedHashMap();
        this.b = hu3Var;
        this.c = hashSet;
        this.d = teVar;
    }

    public uga(xa3 xa3Var, List list) {
        this.a = (byte) 4;
        this.e = xa3Var;
        this.b = new xp7();
        this.c = t7e.a();
        this.d = sn2.k(list);
    }

    public uga(mwc mwcVar, ViewGroup viewGroup) {
        this.a = (byte) 18;
        this.e = mwcVar;
        this.d = viewGroup;
        this.b = new int[2];
        this.c = new int[2];
    }

    private final void l(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    private final void p(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
