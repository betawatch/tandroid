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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class cia implements ld9, nk9, c69 {
    public static cia f;
    public static final String[] h = {"Connection", "Upgrade"};
    public static final String[] n = {"Upgrade", "websocket"};
    public static final String[] r = {"Sec-WebSocket-Version", "13"};
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public cia(File file) {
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
        hashMap.putAll(Y(bufferedReader));
        lp6 lp6Var = (lp6) hashMap.get("content-type");
        String str = lp6Var == null ? null : (String) lp6Var.b.get("boundary");
        if (str != null) {
            int length = str.length() + 2;
            kp6 kp6Var = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                if (readLine.length() == length && readLine.substring(2).equals(str)) {
                    if (kp6Var != null) {
                        kp6Var.d = (jArr[0] - length) - 2;
                        arrayList.add(kp6Var);
                        lp6 lp6Var2 = (lp6) kp6Var.a.get("content-location");
                        hashMap2.put(lp6Var2 == null ? null : lp6Var2.a, kp6Var);
                    }
                    kp6Var = new kp6();
                    kp6Var.b = (File) this.b;
                    kp6Var.a.putAll(Y(bufferedReader));
                    kp6Var.c = jArr[0];
                }
            }
            if (kp6Var != null && kp6Var.c != 0 && kp6Var.d != 0) {
                arrayList.add(kp6Var);
                lp6 lp6Var3 = (lp6) kp6Var.a.get("content-location");
                hashMap2.put(lp6Var3 != null ? lp6Var3.a : null, kp6Var);
            }
        }
        bufferedReader.close();
    }

    public static synchronized cia E() {
        cia ciaVar;
        synchronized (cia.class) {
            ciaVar = f;
            if (ciaVar == null) {
                ciaVar = new cia((byte) 0);
                f = ciaVar;
            }
        }
        return ciaVar;
    }

    public static boolean O() {
        return oj7.e1().getBoolean("voice_field_save_text", true);
    }

    public static void Z(long j, HashMap hashMap) {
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
        lp6 lp6Var = new lp6();
        String[] split = str2.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                int indexOf = trim.indexOf(61);
                if (i == 0 || indexOf < 0) {
                    lp6Var.a = trim;
                } else {
                    String trim2 = trim.substring(0, indexOf).trim();
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (trim3.length() >= 2 && trim3.charAt(0) == '\"' && trim3.charAt(trim3.length() - 1) == '\"') {
                        trim3 = zu2.l(1, 1, trim3);
                    }
                    lp6Var.b.put(trim2, trim3);
                }
            }
        }
        hashMap.put(str.trim().toLowerCase(), lp6Var);
    }

    public final ArrayList A() {
        ArrayList arrayList = new ArrayList();
        for (vu4 vu4Var : ((HashMap) this.c).values()) {
            if (vu4Var != null) {
                arrayList.add(vu4Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final float B() {
        n7 n7Var = ((jyc) this.e).b0;
        if (n7Var == null) {
            return -1.0f;
        }
        if (n7Var.getLayout() != null) {
            return n7Var.getLayout().getHeight();
        }
        return 0.0f;
    }

    public final boolean C(RectF rectF, boolean z) {
        char c;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        jyc jycVar = (jyc) this.e;
        if (jycVar.O != null) {
            ChatActivityEnterView chatActivityEnterView = jycVar.b.a;
            pwa pwaVar = chatActivityEnterView.b2;
            RectF rectF2 = chatActivityEnterView.G4;
            if (pwaVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr3);
                pwaVar.getLocationInWindow(iArr4);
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
                jycVar.O.getLocationInWindow(iArr2);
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
        gw1 gw1Var = ((jyc) this.e).b.a.E3;
        if (gw1Var == null) {
            return 0.0f;
        }
        if (gw1Var.T8 != null) {
            return gw1Var.d9 * 0.2f;
        }
        return gw1Var.Z8 * (gw1Var.b9 != null ? gw1Var.c9 : 1.0f);
    }

    public final float G() {
        az1 az1Var = ((jyc) this.e).b.a.F0;
        return az1Var != null ? az1Var.getTextSize() : bm.M(18.0f);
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
        gw1 gw1Var = ((jyc) this.e).b.a.E3;
        return gw1Var == null || !gw1Var.z();
    }

    public final boolean J() {
        return DictationAsr.Q() && DictationAsr.S().length > 0;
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
            Matcher matcher = o9d.A0.matcher(trim);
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
                throw new Exception(o40.j("Premature end of parens in ", trim));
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
                                    throw new Exception(jo4.q("Premature left-side return of ", str5, " in ", trim));
                                }
                                M(matcher9.group(2), hashMap, zArr, i5);
                                if (zArr[0]) {
                                    throw new Exception(jo4.q("Premature right-side return of ", str5, " in ", trim));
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
        Matcher matcher = o9d.y0.matcher(trim);
        if (matcher.find()) {
            trim = trim.substring(matcher.group(0).length());
        } else {
            Matcher matcher2 = o9d.z0.matcher(trim);
            if (matcher2.find()) {
                trim = trim.substring(matcher2.group(0).length());
                zArr[0] = true;
            }
        }
        L(i, trim, hashMap);
    }

    public final boolean N() {
        gw1 gw1Var = ((jyc) this.e).b.a.E3;
        if (gw1Var == null) {
            return false;
        }
        if (gw1Var.i9 != null) {
            return true;
        }
        Dialog visibleDialog = gw1Var.getVisibleDialog();
        return visibleDialog != null && visibleDialog.isShowing();
    }

    public final void P(vu4 vu4Var) {
        et4 et4Var = vu4Var.c;
        String str = et4Var.e;
        HashMap hashMap = (HashMap) this.c;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(et4Var.e, vu4Var);
        if (iu4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + et4Var);
        }
    }

    public final void Q(vu4 vu4Var) {
        HashMap hashMap = (HashMap) this.c;
        et4 et4Var = vu4Var.c;
        if (et4Var.T) {
            ((lu4) this.e).f(et4Var);
        }
        if (hashMap.get(et4Var.e) == vu4Var && ((vu4) hashMap.put(et4Var.e, null)) != null && iu4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + et4Var);
        }
    }

    public final void R() {
        long uptimeMillis = SystemClock.uptimeMillis();
        Iterator it = ((LinkedHashMap) this.e).values().iterator();
        while (it.hasNext()) {
            r((long[]) it.next(), uptimeMillis);
        }
        this.e = new LinkedHashMap();
    }

    public final void U(float f2) {
        ChatActivityEnterView chatActivityEnterView = ((jyc) this.e).b.a;
        if (Math.abs(chatActivityEnterView.e6 - f2) >= 0.002f) {
            chatActivityEnterView.e6 = f2;
            if (chatActivityEnterView.D2 == null || Float.isNaN(f2)) {
                return;
            }
            chatActivityEnterView.D2.setAlpha(chatActivityEnterView.g6 * chatActivityEnterView.e6);
        }
    }

    public final void V(float f2, float f3) {
        ayc aycVar;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        jyc jycVar = (jyc) this.e;
        c cVar = jycVar.b;
        ayc aycVar2 = jycVar.O;
        boolean z = (aycVar2 == null || aycVar2.Q) ? false : true;
        if (Float.isNaN(f2) || (aycVar = jycVar.O) == null || (jycVar.c == 0 && !z)) {
            cVar.g(Float.NaN, 0.0f);
            return;
        }
        aycVar.getLocationInWindow(iArr2);
        ((ViewGroup) this.d).getLocationInWindow(iArr);
        cVar.g((f2 + iArr2[1]) - iArr[1], f3);
    }

    public final void W(float f2) {
        jyc jycVar = (jyc) this.e;
        n7 n7Var = jycVar.b0;
        if (n7Var == null || Math.abs(n7Var.getAlpha() - f2) <= 0.002f) {
            return;
        }
        jycVar.b0.setAlpha(f2);
    }

    public final void X(float f2, float f3, float f4, float f5) {
        jyc jycVar = (jyc) this.e;
        int[] iArr = jycVar.i0;
        int[] iArr2 = jycVar.h0;
        n7 n7Var = jycVar.b0;
        if (n7Var == null || jycVar.O == null) {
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
        jycVar.O.getLocationInWindow(iArr2);
        n7Var.getLocationInWindow(iArr);
        float translationX = iArr[0] - n7Var.getTranslationX();
        float translationY = iArr[1] - n7Var.getTranslationY();
        n7Var.setTranslationX((iArr2[0] + f2) - translationX);
        n7Var.setTranslationY((iArr2[1] + f3) - translationY);
    }

    public final HashMap Y(BufferedReader bufferedReader) {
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
                            sb = jo4.r(trim3);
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

    public final void a(wv7 wv7Var) {
        ((ArrayList) this.c).add(wv7Var);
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
    public final Object a0(rz2 rz2Var) {
        x0a x0aVar;
        int i;
        mq7 mq7Var;
        Throwable th;
        mq7 mq7Var2;
        cia ciaVar;
        try {
            if (rz2Var instanceof x0a) {
                x0aVar = (x0a) rz2Var;
                int i2 = x0aVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    x0aVar.e = i2 - TLObject.FLAG_31;
                    Object obj = x0aVar.c;
                    i = x0aVar.e;
                    qjc qjcVar = qjc.a;
                    m03 m03Var = m03.a;
                    if (i != 0) {
                        e9f.b(obj);
                        if (!(((gs2) this.c).v() instanceof tv5)) {
                            return qjcVar;
                        }
                        mq7Var = (mq7) this.b;
                        x0aVar.a = this;
                        x0aVar.b = mq7Var;
                        x0aVar.e = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                vrb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            mq7Var2 = x0aVar.b;
                            ciaVar = x0aVar.a;
                            try {
                                e9f.b(obj);
                                ((gs2) ciaVar.c).B(qjcVar);
                                mq7Var2.f(null);
                                return qjcVar;
                            } catch (Throwable th2) {
                                th = th2;
                                mq7Var2.f(null);
                                throw th;
                            }
                        }
                        mq7 mq7Var3 = x0aVar.b;
                        cia ciaVar2 = x0aVar.a;
                        e9f.b(obj);
                        mq7Var = mq7Var3;
                        this = ciaVar2;
                    }
                    if (((gs2) this.c).v() instanceof tv5) {
                        mq7Var.f(null);
                        return qjcVar;
                    }
                    x0aVar.a = this;
                    x0aVar.b = mq7Var;
                    x0aVar.e = 2;
                    if (this.l(x0aVar) != m03Var) {
                        ciaVar = this;
                        mq7Var2 = mq7Var;
                        ((gs2) ciaVar.c).B(qjcVar);
                        mq7Var2.f(null);
                        return qjcVar;
                    }
                    return m03Var;
                }
            }
            if (((gs2) this.c).v() instanceof tv5) {
            }
        } catch (Throwable th3) {
            mq7 mq7Var4 = mq7Var;
            th = th3;
            mq7Var2 = mq7Var4;
            mq7Var2.f(null);
            throw th;
        }
        x0aVar = new x0a(this, rz2Var);
        Object obj2 = x0aVar.c;
        i = x0aVar.e;
        qjc qjcVar2 = qjc.a;
        m03 m03Var2 = m03.a;
        if (i != 0) {
        }
    }

    public final void b(et4 et4Var) {
        if (((ArrayList) this.b).contains(et4Var)) {
            lm4.i(et4Var, "Fragment already added: ");
            return;
        }
        synchronized (((ArrayList) this.b)) {
            ((ArrayList) this.b).add(et4Var);
        }
        et4Var.w = true;
    }

    public final gi0 b0(List list) {
        gi0 gi0Var;
        HashMap hashMap = (HashMap) this.d;
        ArrayList e = e(list);
        if (e.size() < 2) {
            return (gi0) p1f.a(e, null);
        }
        Collections.sort(e, new wa((byte) 8));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((gi0) e.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= e.size()) {
                break;
            }
            gi0 gi0Var2 = (gi0) e.get(i3);
            if (i2 == gi0Var2.c) {
                arrayList.add(new Pair(gi0Var2.b, Integer.valueOf(gi0Var2.d)));
                i3++;
            } else if (arrayList.size() == 1) {
                return (gi0) e.get(0);
            }
        }
        gi0 gi0Var3 = (gi0) hashMap.get(arrayList);
        if (gi0Var3 != null) {
            return gi0Var3;
        }
        List subList = e.subList(0, arrayList.size());
        int i4 = 0;
        for (int i5 = 0; i5 < subList.size(); i5++) {
            i4 += ((gi0) subList.get(i5)).d;
        }
        int nextInt = ((Random) this.e).nextInt(i4);
        int i6 = 0;
        while (true) {
            if (i >= subList.size()) {
                gi0Var = (gi0) p1f.b(subList);
                break;
            }
            gi0Var = (gi0) subList.get(i);
            i6 += gi0Var.d;
            if (nextInt < i6) {
                break;
            }
            i++;
        }
        hashMap.put(arrayList, gi0Var);
        return gi0Var;
    }

    public final Bundle c0(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.d;
        return bundle != null ? (Bundle) hashMap.put(str, bundle) : (Bundle) hashMap.remove(str);
    }

    public final Object clone() {
        switch (this.a) {
            case 11:
                cia ciaVar = new cia((byte) 11);
                ciaVar.c = new ArrayList((ArrayList) this.c);
                ciaVar.d = new ArrayList((ArrayList) this.d);
                ciaVar.b = (String) this.b;
                ciaVar.e = (String) this.e;
                return ciaVar;
            default:
                return super.clone();
        }
    }

    @Override // nk9
    public final void d() {
        bm.g3(new hk9((gw1) this.b, (Activity) this.c, (cyb) this.d, (db7) this.e, (byte) 2), 200L);
    }

    public final ArrayList e(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.b;
        Z(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.c;
        Z(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            gi0 gi0Var = (gi0) list.get(i);
            if (!hashMap.containsKey(gi0Var.b) && !hashMap2.containsKey(Integer.valueOf(gi0Var.c))) {
                arrayList.add(gi0Var);
            }
        }
        return arrayList;
    }

    public final a50 f() {
        c67 c67Var;
        if (!((l2c) this.d).p() && (c67Var = (c67) this.e) != null) {
            o7f.f(((l2c) this.d).b(c67Var.a) != -1);
        }
        return new a50(this);
    }

    @Override // nk9
    public final void g() {
        bm.g3(new nn1((gw1) this.b, (db7) this.e, (byte) 8), 200L);
    }

    @Override // c69
    public final Object get() {
        return new s9d((Executor) ((c69) this.b).get(), (d1a) ((c69) this.c).get(), (lp3) ((en9) this.d).get(), (d1a) ((c69) this.e).get());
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

    public final boolean i() {
        ChatActivityEnterView chatActivityEnterView = ((jyc) this.e).b.a;
        return (chatActivityEnterView.P || si3.B(chatActivityEnterView.F3)) ? false : true;
    }

    public final rm0 j(ayc aycVar) {
        rm0 rm0Var;
        jm0 jm0Var;
        ChatActivityEnterView chatActivityEnterView = ((jyc) this.e).b.a;
        int i = ChatActivityEnterView.U7;
        ac2 F0 = chatActivityEnterView.F0();
        tm0 tm0Var = chatActivityEnterView.K1;
        if (tm0Var == null || F0 == null || (rm0Var = F0.r) == null || (jm0Var = rm0Var.w) == null) {
            return null;
        }
        return tm0Var.c(aycVar, jm0Var, false);
    }

    @Override // nk9
    public final void k() {
        gw1 gw1Var = (gw1) this.b;
        gw1Var.showDialog(new ut8((e) gw1Var, 3, true));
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
    public final Object l(rz2 rz2Var) {
        ka3 ka3Var;
        int i;
        f93 f93Var;
        jb3 jb3Var = (jb3) this.e;
        if (rz2Var instanceof ka3) {
            ka3Var = (ka3) rz2Var;
            int i2 = ka3Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ka3Var.d = i2 - TLObject.FLAG_31;
                Object obj = ka3Var.b;
                i = ka3Var.d;
                if (i != 0) {
                    e9f.b(obj);
                    List list = (List) this.d;
                    m03 m03Var = m03.a;
                    if (list == null || list.isEmpty()) {
                        ka3Var.a = this;
                        ka3Var.d = 1;
                        obj = jb3Var.h(false, ka3Var);
                    } else {
                        zx5 c = jb3Var.c();
                        na3 na3Var = new na3(jb3Var, this, null);
                        ka3Var.a = this;
                        ka3Var.d = 2;
                        obj = c.c(na3Var, ka3Var);
                    }
                    return m03Var;
                }
                if (i == 1) {
                    this = ka3Var.a;
                    e9f.b(obj);
                    f93Var = (f93) obj;
                } else {
                    if (i != 2) {
                        vrb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = ka3Var.a;
                    e9f.b(obj);
                    f93Var = (f93) obj;
                }
                ((jb3) this.e).h.W(f93Var);
                return qjc.a;
            }
        }
        ka3Var = new ka3(this, rz2Var);
        Object obj2 = ka3Var.b;
        i = ka3Var.d;
        if (i != 0) {
        }
        ((jb3) this.e).h.W(f93Var);
        return qjc.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f2  */
    @Override // ld9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(View view, ae9 ae9Var, boolean z, boolean z2) {
        float f2;
        float f3;
        be9 be9Var;
        yd9 k;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        be9 be9Var2;
        yd9 k2;
        float f8;
        int i2;
        float f9;
        float f10 = 0.0f;
        switch (this.a) {
            case 13:
                gw1 gw1Var = (gw1) this.b;
                rg0 K6 = gw1Var.K6(((db7) this.c).f1(), true);
                if (K6 instanceof yd2) {
                    be9 be9Var3 = ((yd2) K6).O;
                    yd9 k3 = be9Var3.k(ae9Var);
                    if (k3 == null) {
                        f5 = 0.0f;
                        f2 = f10;
                        f3 = f5;
                        gw1Var.tb(K6, (db7) this.c, (md9) this.d, view, f2, f3, ae9Var, false, (ae9Var == null && ae9Var.a) ? true : z, z2, false);
                        ((gr8) this.e).b(false);
                        break;
                    } else {
                        f10 = be9Var3.b + k3.w + (k3.z / 2.0f);
                        f4 = be9Var3.c + k3.x;
                        i = k3.A;
                    }
                } else if (!(K6 instanceof lm1) || (k = (be9Var = ((lm1) K6).a0).k(ae9Var)) == null) {
                    f2 = 0.0f;
                    f3 = 0.0f;
                    gw1Var.tb(K6, (db7) this.c, (md9) this.d, view, f2, f3, ae9Var, false, (ae9Var == null && ae9Var.a) ? true : z, z2, false);
                    ((gr8) this.e).b(false);
                } else {
                    f10 = be9Var.b + k.w + (k.z / 2.0f);
                    f4 = be9Var.c + k.x;
                    i = k.A;
                }
                f5 = (i / 2.0f) + f4;
                f2 = f10;
                f3 = f5;
                gw1Var.tb(K6, (db7) this.c, (md9) this.d, view, f2, f3, ae9Var, false, (ae9Var == null && ae9Var.a) ? true : z, z2, false);
                ((gr8) this.e).b(false);
                break;
            default:
                gw1 gw1Var2 = (gw1) this.b;
                rg0 K62 = gw1Var2.K6(((db7) this.c).f1(), true);
                if (K62 instanceof yd2) {
                    be9 be9Var4 = ((yd2) K62).O;
                    yd9 k4 = be9Var4.k(ae9Var);
                    if (k4 == null) {
                        f9 = 0.0f;
                        f6 = f10;
                        f7 = f9;
                        gw1Var2.tb(K62, (db7) this.c, (md9) this.d, view, f6, f7, ae9Var, false, (ae9Var == null && ae9Var.a) ? true : z, z2, false);
                        ((w3c) this.e).b(false);
                        break;
                    } else {
                        f10 = be9Var4.b + k4.w + (k4.z / 2.0f);
                        f8 = be9Var4.c + k4.x;
                        i2 = k4.A;
                    }
                } else if (!(K62 instanceof lm1) || (k2 = (be9Var2 = ((lm1) K62).a0).k(ae9Var)) == null) {
                    f6 = 0.0f;
                    f7 = 0.0f;
                    gw1Var2.tb(K62, (db7) this.c, (md9) this.d, view, f6, f7, ae9Var, false, (ae9Var == null && ae9Var.a) ? true : z, z2, false);
                    ((w3c) this.e).b(false);
                } else {
                    f10 = be9Var2.b + k2.w + (k2.z / 2.0f);
                    f8 = be9Var2.c + k2.x;
                    i2 = k2.A;
                }
                f9 = (i2 / 2.0f) + f8;
                f6 = f10;
                f7 = f9;
                gw1Var2.tb(K62, (db7) this.c, (md9) this.d, view, f6, f7, ae9Var, false, (ae9Var == null && ae9Var.a) ? true : z, z2, false);
                ((w3c) this.e).b(false);
                break;
        }
    }

    @Override // ld9
    public final boolean n() {
        byte b = this.a;
        return true;
    }

    @Override // ld9
    public final boolean o() {
        byte b = this.a;
        return false;
    }

    public final void r(long[] jArr, long j) {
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
                TLRPC.Chat M0 = oj7.s1(i2).M0(Long.valueOf(-j2));
                he4 he4Var = new he4(j2, (M0 == null || M0.min) ? 0L : M0.access_hash, i, "list_view", null, "chat_list", null, ee4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j3) / 1000)), Utilities.b.nextLong());
                he4Var.i = Integer.valueOf((int) (j - j3));
                String i3 = ee4.i(i2);
                if (i3 != null) {
                    ee4.e.postRunnable(new xd4(i3, he4Var, b));
                }
            }
        }
    }

    public final void s(hw7 hw7Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.c).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.c).size());
            ArrayList arrayList2 = (ArrayList) this.c;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                wv7 wv7Var = (wv7) obj;
                IconCompat a = wv7Var.a();
                boolean z = wv7Var.d;
                Bundle bundle2 = wv7Var.a;
                Notification.Action.Builder a2 = sw7.a(a != null ? x0f.a(a, null) : null, wv7Var.h, wv7Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    tw7.a(a2, z);
                }
                if (i2 >= 31) {
                    uw7.a(a2, false);
                }
                rw7.a(a2, bundle3);
                vi9[] vi9VarArr = wv7Var.c;
                if (vi9VarArr != null) {
                    for (RemoteInput remoteInput : vi9.a(vi9VarArr)) {
                        rw7.b(a2, remoteInput);
                    }
                }
                arrayList.add(rw7.c(a2));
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
        Bundle bundle4 = hw7Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            hw7Var.v = bundle4;
        }
        bundle4.putBundle("android.wearable.EXTENSIONS", bundle);
    }

    @Override // ld9
    public final void t(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
        byte b = this.a;
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                return ((yl4) this.e).toString();
            default:
                return super.toString();
        }
    }

    @Override // ld9
    public final void u() {
        byte b = this.a;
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
            cg4.g(e, true);
        }
        return TextUtils.join("", arrayList);
    }

    public final et4 w(String str) {
        vu4 vu4Var = (vu4) ((HashMap) this.c).get(str);
        if (vu4Var != null) {
            return vu4Var.c;
        }
        return null;
    }

    public final et4 x(String str) {
        for (vu4 vu4Var : ((HashMap) this.c).values()) {
            if (vu4Var != null) {
                et4 et4Var = vu4Var.c;
                if (!str.equals(et4Var.e)) {
                    et4Var = et4Var.M.c.x(str);
                }
                if (et4Var != null) {
                    return et4Var;
                }
            }
        }
        return null;
    }

    @Override // ld9
    public final boolean y() {
        byte b = this.a;
        return false;
    }

    public final ArrayList z() {
        ArrayList arrayList = new ArrayList();
        for (vu4 vu4Var : ((HashMap) this.c).values()) {
            if (vu4Var != null) {
                arrayList.add(vu4Var);
            }
        }
        return arrayList;
    }

    private final void S() {
    }

    private final void T() {
    }

    public /* synthetic */ cia(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public /* synthetic */ cia(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public cia(l03 l03Var, gb3 gb3Var, uj1 uj1Var) {
        this.a = (byte) 15;
        this.b = l03Var;
        this.c = uj1Var;
        this.d = z6e.a(ConnectionsManager.DEFAULT_DATACENTER_ID, null, 6);
        this.e = new ekd((byte) 7);
        u16 u16Var = (u16) l03Var.c().get(cm5.c);
        if (u16Var != null) {
            u16Var.invokeOnCompletion(new rp7(gb3Var, this, (byte) 1));
        }
    }

    public /* synthetic */ cia(byte b, boolean z) {
        this.a = b;
    }

    public cia(String str, String str2, String str3, boolean z) {
        this.a = (byte) 1;
        this.b = str;
        this.c = str2;
        this.d = str3;
        URI.create((z ? "wss" : "ws") + "://" + str2 + str3);
    }

    public cia(ca3 ca3Var, ia3 ia3Var, z68 z68Var) {
        this.a = (byte) 12;
        this.c = ca3Var;
        this.d = ia3Var;
        this.e = z68Var;
    }

    public cia(byte b) {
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

    public cia(String str) {
        this.a = (byte) 19;
        this.c = new ArrayList();
        this.d = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
        this.e = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
        this.b = str;
    }

    public cia(is4 is4Var) {
        this.a = (byte) 2;
        this.b = is4Var;
        this.c = null;
        this.d = l2c.a;
        this.e = null;
    }

    public cia(li9 li9Var, qq7 qq7Var, yt4 yt4Var, qq7 qq7Var2) {
        Object obj;
        this.a = (byte) 10;
        if (li9Var != null) {
            obj = bv5.q(li9Var);
        } else {
            zu5 zu5Var = bv5.b;
            obj = li9.e;
        }
        this.b = obj;
        this.c = qq7Var;
        this.d = yt4Var;
        this.e = qq7Var2;
    }

    public cia(wu3 wu3Var, HashSet hashSet, te teVar) {
        this.a = (byte) 5;
        this.e = new LinkedHashMap();
        this.b = wu3Var;
        this.c = hashSet;
        this.d = teVar;
    }

    public cia(jb3 jb3Var, List list) {
        this.a = (byte) 4;
        this.e = jb3Var;
        this.b = new mq7();
        this.c = y9e.a();
        this.d = eo2.k(list);
    }

    public cia(jyc jycVar, ViewGroup viewGroup) {
        this.a = (byte) 18;
        this.e = jycVar;
        this.d = viewGroup;
        this.b = new int[2];
        this.c = new int[2];
    }

    private final void p(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    private final void q(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
