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
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.graphics.drawable.IconCompat;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class a3d implements i09, v79, af9, j09 {
    public static volatile a3d f;
    public static final x08 h = new x08();
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public a3d(File file) {
        this.a = (byte) 7;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        HashMap hashMap2 = new HashMap();
        this.d = hashMap2;
        long[] jArr = new long[1];
        this.e = jArr;
        this.b = file;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
        hashMap.putAll(K(bufferedReader));
        xk6 xk6Var = (xk6) hashMap.get("content-type");
        String str = xk6Var == null ? null : (String) xk6Var.b.get("boundary");
        if (str != null) {
            int length = str.length() + 2;
            wk6 wk6Var = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                if (readLine.length() == length && readLine.substring(2).equals(str)) {
                    if (wk6Var != null) {
                        wk6Var.d = (jArr[0] - length) - 2;
                        arrayList.add(wk6Var);
                        xk6 xk6Var2 = (xk6) wk6Var.a.get("content-location");
                        hashMap2.put(xk6Var2 == null ? null : xk6Var2.a, wk6Var);
                    }
                    wk6Var = new wk6();
                    wk6Var.b = (File) this.b;
                    wk6Var.a.putAll(K(bufferedReader));
                    wk6Var.c = jArr[0];
                }
            }
            if (wk6Var != null && wk6Var.c != 0 && wk6Var.d != 0) {
                arrayList.add(wk6Var);
                xk6 xk6Var3 = (xk6) wk6Var.a.get("content-location");
                hashMap2.put(xk6Var3 != null ? xk6Var3.a : null, wk6Var);
            }
        }
        bufferedReader.close();
    }

    public static void g(String str, String str2, HashMap hashMap) {
        xk6 xk6Var = new xk6();
        String[] split = str2.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                int indexOf = trim.indexOf(61);
                if (i == 0 || indexOf < 0) {
                    xk6Var.a = trim;
                } else {
                    String trim2 = trim.substring(0, indexOf).trim();
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (trim3.length() >= 2 && trim3.charAt(0) == '\"' && trim3.charAt(trim3.length() - 1) == '\"') {
                        trim3 = ls2.m(1, 1, trim3);
                    }
                    xk6Var.b.put(trim2, trim3);
                }
            }
        }
        hashMap.put(str.trim().toLowerCase(), xk6Var);
    }

    public final void A(int i, String str, HashMap hashMap) {
        String trim = str.trim();
        if (TextUtils.isEmpty(trim)) {
            return;
        }
        if (trim.charAt(0) == '(') {
            Matcher matcher = w2d.A0.matcher(trim);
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
                        A(i, trim.substring(1, matcher.start()), hashMap);
                        trim = trim.substring(matcher.end()).trim();
                        if (TextUtils.isEmpty(trim)) {
                            return;
                        }
                    }
                }
            }
            if (i2 != 0) {
                throw new Exception(b00.i("Premature end of parens in ", trim));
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
                    A(i - 1, matcher2.group(3), hashMap);
                    String group = matcher2.group(2);
                    if (TextUtils.isEmpty(group)) {
                        hashMap.put(matcher2.group(1), "");
                        return;
                    } else {
                        A(i, group, hashMap);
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
                            A(i - 1, matcher3.group(2), hashMap);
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
                                ArrayList arrayList = (ArrayList) this.b;
                                Matcher matcher5 = Pattern.compile("(?:var\\s+)?" + Pattern.quote(group2) + "\\s*=\\s*\\{\\s*(((?:[a-zA-Z$0-9]+|\"[a-zA-Z$0-9]+\"|'[a-zA-Z$0-9]+')\\s*:\\s*function\\(.*?\\)\\s*\\{.*?\\}(?:,\\s*)?)*)\\}\\s*;").matcher((String) this.c);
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
                                        A(i, str4, hashMap);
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
                            A(i - 1, matcher7.group(2), hashMap);
                            return;
                        }
                        int i4 = 0;
                        while (true) {
                            String[] strArr2 = (String[]) this.d;
                            if (i4 >= strArr2.length) {
                                Locale locale4 = Locale.US;
                                Matcher matcher8 = Pattern.compile("^([a-zA-Z_$][a-zA-Z_$0-9]*)\\(([a-zA-Z0-9_$,]*)\\)$").matcher(trim);
                                if (matcher8.find()) {
                                    r(matcher8.group(1));
                                }
                                throw new Exception("Unsupported JS expression ".concat(trim));
                            }
                            String str5 = strArr2[i4];
                            Locale locale5 = Locale.US;
                            Matcher matcher9 = Pattern.compile("(.+?)" + Pattern.quote(str5) + "(.+)").matcher(trim);
                            if (matcher9.find()) {
                                boolean[] zArr = new boolean[1];
                                int i5 = i - 1;
                                B(matcher9.group(1), hashMap, zArr, i5);
                                if (zArr[0]) {
                                    throw new Exception(se4.r("Premature left-side return of ", str5, " in ", trim));
                                }
                                B(matcher9.group(2), hashMap, zArr, i5);
                                if (zArr[0]) {
                                    throw new Exception(se4.r("Premature right-side return of ", str5, " in ", trim));
                                }
                            }
                            i4++;
                        }
                    }
                }
            }
        }
    }

    public final void B(String str, HashMap hashMap, boolean[] zArr, int i) {
        if (i < 0) {
            throw new Exception("recursion limit reached");
        }
        zArr[0] = false;
        String trim = str.trim();
        Matcher matcher = w2d.y0.matcher(trim);
        if (matcher.find()) {
            trim = trim.substring(matcher.group(0).length());
        } else {
            Matcher matcher2 = w2d.z0.matcher(trim);
            if (matcher2.find()) {
                trim = trim.substring(matcher2.group(0).length());
                zArr[0] = true;
            }
        }
        A(i, trim, hashMap);
    }

    public final boolean C() {
        cv1 cv1Var = ((wrc) this.e).b.a.E3;
        if (cv1Var == null) {
            return false;
        }
        if (cv1Var.i9 != null) {
            return true;
        }
        Dialog visibleDialog = cv1Var.getVisibleDialog();
        return visibleDialog != null && visibleDialog.isShowing();
    }

    public final boolean D() {
        return ((ArrayList) this.d).isEmpty();
    }

    public final void G(float f2) {
        ChatActivityEnterView chatActivityEnterView = ((wrc) this.e).b.a;
        if (Math.abs(chatActivityEnterView.d6 - f2) >= 0.002f) {
            chatActivityEnterView.d6 = f2;
            if (chatActivityEnterView.D2 == null || Float.isNaN(f2)) {
                return;
            }
            chatActivityEnterView.D2.setAlpha(chatActivityEnterView.f6 * chatActivityEnterView.d6);
        }
    }

    public final void H(float f2, float f3) {
        orc orcVar;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        wrc wrcVar = (wrc) this.e;
        c cVar = wrcVar.b;
        orc orcVar2 = wrcVar.L;
        boolean z = (orcVar2 == null || orcVar2.R) ? false : true;
        if (Float.isNaN(f2) || (orcVar = wrcVar.L) == null || (wrcVar.c == 0 && !z)) {
            cVar.g(Float.NaN, 0.0f);
            return;
        }
        orcVar.getLocationInWindow(iArr2);
        ((ViewGroup) this.d).getLocationInWindow(iArr);
        cVar.g((f2 + iArr2[1]) - iArr[1], f3);
    }

    public final void I() {
        wrc wrcVar = (wrc) this.e;
        String trim = wrcVar.n.trim();
        if (trim.isEmpty()) {
            return;
        }
        Log.d("VoiceLive", "field: send " + trim.length() + " chars as text");
        wrcVar.n("field send");
        ChatActivityEnterView chatActivityEnterView = wrcVar.b.a;
        int i = ChatActivityEnterView.X7;
        chatActivityEnterView.N2(trim, new pv1(chatActivityEnterView, (byte) 21));
    }

    public final void J(float f2, float f3, float f4, float f5) {
        wrc wrcVar = (wrc) this.e;
        int[] iArr = wrcVar.f0;
        int[] iArr2 = wrcVar.e0;
        l7 l7Var = wrcVar.Y;
        if (l7Var == null || wrcVar.L == null) {
            return;
        }
        int max = Math.max(1, Math.round(f4 - f2));
        int max2 = Math.max(1, Math.round(f5 - f3));
        ViewGroup.LayoutParams layoutParams = l7Var.getLayoutParams();
        if (layoutParams != null && (layoutParams.width != max || layoutParams.height != max2)) {
            layoutParams.width = max;
            layoutParams.height = max2;
            l7Var.setLayoutParams(layoutParams);
        }
        Rect clipBounds = l7Var.getClipBounds();
        if (clipBounds == null || clipBounds.width() != max || clipBounds.height() != max2 || clipBounds.left != 0 || clipBounds.top != 0) {
            l7Var.setClipBounds(new Rect(0, 0, max, max2));
        }
        wrcVar.L.getLocationInWindow(iArr2);
        l7Var.getLocationInWindow(iArr);
        float translationX = iArr[0] - l7Var.getTranslationX();
        float translationY = iArr[1] - l7Var.getTranslationY();
        l7Var.setTranslationX((iArr2[0] + f2) - translationX);
        l7Var.setTranslationY((iArr2[1] + f3) - translationY);
    }

    public final HashMap K(BufferedReader bufferedReader) {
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
                            sb = se4.s(trim3);
                            str = trim2;
                        } else {
                            g(trim2, trim3, hashMap);
                        }
                    }
                } else {
                    sb.append(trim);
                    if (!trim.endsWith(";")) {
                        break;
                    }
                }
            }
            g(str, sb.toString(), hashMap);
        }
        if (str != null && sb != null) {
            g(str, sb.toString(), hashMap);
        }
        return hashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    public final void L() {
        boolean z;
        if (((z2d) this.c) == null) {
            z2d z2dVar = (z2d) ((ArrayDeque) this.b).pollFirst();
            this.c = z2dVar;
            if (z2dVar != null) {
                ?? r2 = 0;
                r2 = 0;
                r2 = 0;
                r2 = 0;
                x2d x2dVar = new x2d(this, z2dVar, r2);
                this.d = x2dVar;
                hl.e3(x2dVar, 10000L);
                y09 y09Var = z2dVar.b;
                String str = y09Var.b;
                String str2 = y09Var.f;
                y2d y2dVar = new y2d(this, z2dVar);
                er9 k = e3d.k(str);
                byte[] f2 = e3d.f(str2);
                if (k != null && f2 != null) {
                    byte b = 1;
                    try {
                        z = q3d.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        ed4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (e3d.y) {
                            e3d e3dVar = e3d.A;
                            if (e3dVar != null) {
                                e3dVar.q();
                                e3d.A = null;
                            }
                            try {
                                e3d e3dVar2 = new e3d(k, str2, f2);
                                e3d.A = e3dVar2;
                                e3dVar2.x = y2dVar;
                                ur urVar = ur.f;
                                if (urVar != null) {
                                    urVar.d.add(e3dVar2);
                                }
                                e3dVar2.j.execute(new b3d(e3dVar2, b));
                                hl.d3(new b3d(e3dVar2, (byte) 2));
                                r2 = e3d.A.i.getLocalPort();
                            } catch (Exception e) {
                                ed4.g(e, true);
                                e3d e3dVar3 = e3d.A;
                                if (e3dVar3 != null) {
                                    e3dVar3.q();
                                    e3d.A = null;
                                }
                            }
                        }
                    }
                }
                z2dVar.d = r2;
                if (r2 == 0) {
                    s(z2dVar);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f2  */
    @Override // v79
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(View view, k89 k89Var, boolean z, boolean z2) {
        float f2;
        float f3;
        l89 l89Var;
        i89 k;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        l89 l89Var2;
        i89 k2;
        float f8;
        int i2;
        float f9;
        float f10 = 0.0f;
        switch (this.a) {
            case 12:
                cv1 cv1Var = (cv1) this.b;
                jf0 K6 = cv1Var.K6(((a77) this.c).e1(), true);
                if (K6 instanceof fc2) {
                    l89 l89Var3 = ((fc2) K6).O;
                    i89 k3 = l89Var3.k(k89Var);
                    if (k3 == null) {
                        f5 = 0.0f;
                        f2 = f10;
                        f3 = f5;
                        cv1Var.vb(K6, (a77) this.c, (w79) this.d, view, f2, f3, k89Var, false, (k89Var == null && k89Var.a) ? true : z, z2, false);
                        ((ul8) this.e).b(false);
                        break;
                    } else {
                        f10 = l89Var3.b + k3.w + (k3.z / 2.0f);
                        f4 = l89Var3.c + k3.x;
                        i = k3.A;
                    }
                } else if (!(K6 instanceof fl1) || (k = (l89Var = ((fl1) K6).F0).k(k89Var)) == null) {
                    f2 = 0.0f;
                    f3 = 0.0f;
                    cv1Var.vb(K6, (a77) this.c, (w79) this.d, view, f2, f3, k89Var, false, (k89Var == null && k89Var.a) ? true : z, z2, false);
                    ((ul8) this.e).b(false);
                } else {
                    f10 = l89Var.b + k.w + (k.z / 2.0f);
                    f4 = l89Var.c + k.x;
                    i = k.A;
                }
                f5 = (i / 2.0f) + f4;
                f2 = f10;
                f3 = f5;
                cv1Var.vb(K6, (a77) this.c, (w79) this.d, view, f2, f3, k89Var, false, (k89Var == null && k89Var.a) ? true : z, z2, false);
                ((ul8) this.e).b(false);
                break;
            default:
                cv1 cv1Var2 = (cv1) this.b;
                jf0 K62 = cv1Var2.K6(((a77) this.c).e1(), true);
                if (K62 instanceof fc2) {
                    l89 l89Var4 = ((fc2) K62).O;
                    i89 k4 = l89Var4.k(k89Var);
                    if (k4 == null) {
                        f9 = 0.0f;
                        f6 = f10;
                        f7 = f9;
                        cv1Var2.vb(K62, (a77) this.c, (w79) this.d, view, f6, f7, k89Var, false, (k89Var == null && k89Var.a) ? true : z, z2, false);
                        ((ixb) this.e).b(false);
                        break;
                    } else {
                        f10 = l89Var4.b + k4.w + (k4.z / 2.0f);
                        f8 = l89Var4.c + k4.x;
                        i2 = k4.A;
                    }
                } else if (!(K62 instanceof fl1) || (k2 = (l89Var2 = ((fl1) K62).F0).k(k89Var)) == null) {
                    f6 = 0.0f;
                    f7 = 0.0f;
                    cv1Var2.vb(K62, (a77) this.c, (w79) this.d, view, f6, f7, k89Var, false, (k89Var == null && k89Var.a) ? true : z, z2, false);
                    ((ixb) this.e).b(false);
                } else {
                    f10 = l89Var2.b + k2.w + (k2.z / 2.0f);
                    f8 = l89Var2.c + k2.x;
                    i2 = k2.A;
                }
                f9 = (i2 / 2.0f) + f8;
                f6 = f10;
                f7 = f9;
                cv1Var2.vb(K62, (a77) this.c, (w79) this.d, view, f6, f7, k89Var, false, (k89Var == null && k89Var.a) ? true : z, z2, false);
                ((ixb) this.e).b(false);
                break;
        }
    }

    @Override // v79
    public final boolean b() {
        byte b = this.a;
        return true;
    }

    @Override // v79
    public final boolean c() {
        byte b = this.a;
        return false;
    }

    public final Object clone() {
        switch (this.a) {
            case 10:
                a3d a3dVar = new a3d((byte) 10);
                a3dVar.b = new ArrayList((ArrayList) this.b);
                a3dVar.c = new ArrayList((ArrayList) this.c);
                a3dVar.d = (String) this.d;
                a3dVar.e = (String) this.e;
                return a3dVar;
            default:
                return super.clone();
        }
    }

    @Override // af9
    public final void d() {
        hl.e3(new ue9((cv1) this.b, (Activity) this.c, (trb) this.d, (a77) this.e, (byte) 2), 200L);
    }

    public final void e(nq7 nq7Var) {
        ((ArrayList) this.b).add(nq7Var);
    }

    @Override // af9
    public final void f() {
        hl.e3(new hm1((cv1) this.b, (a77) this.e, (byte) 8), 200L);
    }

    @Override // j09
    public final Object get() {
        switch (this.a) {
            case 5:
                return new jk4((mj4) ((h44) this.b).b, (uea) ((i09) this.c).get(), (xx2) ((h44) this.d).b, (sea) ((i09) this.e).get());
            default:
                return new nca((Executor) ((j09) this.b).get(), (uv9) ((j09) this.c).get(), (cn3) ((er9) this.d).get(), (uv9) ((j09) this.e).get());
        }
    }

    public final void h(String str, String[] strArr) {
        HashMap hashMap = new HashMap();
        for (String str2 : strArr) {
            hashMap.put(str2, "");
        }
        boolean[] zArr = new boolean[1];
        for (String str3 : str.split(";")) {
            B(str3, hashMap, zArr, 100);
            if (zArr[0]) {
                return;
            }
        }
    }

    @Override // af9
    public final void i() {
        cv1 cv1Var = (cv1) this.b;
        cv1Var.showDialog(new io8((e) cv1Var, 3, true));
    }

    @Override // v79
    public final void j(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
        byte b = this.a;
    }

    public final jl0 k(orc orcVar) {
        jl0 jl0Var;
        bl0 bl0Var;
        ChatActivityEnterView chatActivityEnterView = ((wrc) this.e).b.a;
        int i = ChatActivityEnterView.X7;
        ha2 G0 = chatActivityEnterView.G0();
        ll0 ll0Var = chatActivityEnterView.K1;
        if (ll0Var == null || G0 == null || (jl0Var = G0.r) == null || (bl0Var = jl0Var.w) == null) {
            return null;
        }
        return ll0Var.c(orcVar, bl0Var, false);
    }

    public final void l(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.d;
        canvas.clipRect(0, 0, i, hl.M(14.66f));
        RectF rectF = hl.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, hl.M(14.66f));
        canvas.saveLayerAlpha(rectF, lq7.d4, 31);
        if (xd6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int M = i - hl.M(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            bg3 bg3Var = (bg3) arrayList.get(i2);
            M = tn8.B(4.0f, bg3Var.g, M);
            if (M < 0) {
                break;
            }
            if (xd6.a0) {
                canvas.translate(-bg3Var.g, 0.0f);
                bg3Var.a(canvas);
                canvas.translate(-hl.M(4.0f), 0.0f);
            } else {
                bg3Var.a(canvas);
                canvas.translate(hl.M(4.0f) + bg3Var.g, 0.0f);
            }
            i2++;
        }
        if (i2 < arrayList.size()) {
            int size = arrayList.size() - i2;
            bg3 bg3Var2 = (bg3) this.e;
            if (bg3Var2 == null || bg3Var2.a != size) {
                ag3 ag3Var = (ag3) this.b;
                bg3 bg3Var3 = new bg3();
                bg3Var3.a = size;
                mob mobVar = new mob(jl9.j(size, "+"), 10.0f, hl.o());
                mobVar.q(ag3Var);
                bg3Var3.c = mobVar;
                int M2 = hl.M(9.32f);
                mob mobVar2 = bg3Var3.c;
                bg3Var3.g = M2 + ((int) mobVar2.c);
                mobVar2.h();
                int i3 = xrb.n8;
                bg3Var3.f = i3;
                bg3Var3.e = true;
                bg3Var3.d = xrb.w0(null, i3, false);
                this.e = bg3Var3;
                bg3Var2 = bg3Var3;
            }
            if (xd6.a0) {
                canvas.translate(-bg3Var2.g, 0.0f);
                ((bg3) this.e).a(canvas);
                canvas.translate(-hl.M(4.0f), 0.0f);
            } else {
                bg3Var2.a(canvas);
                canvas.translate(hl.M(4.0f) + ((bg3) this.e).g, 0.0f);
            }
        }
        canvas.restore();
    }

    @Override // v79
    public final void n() {
        byte b = this.a;
    }

    public final void p(yq7 yq7Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.b).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.b).size());
            ArrayList arrayList2 = (ArrayList) this.b;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                nq7 nq7Var = (nq7) obj;
                IconCompat a = nq7Var.a();
                boolean z = nq7Var.d;
                Bundle bundle2 = nq7Var.a;
                Notification.Action.Builder a2 = jr7.a(a != null ? fue.a(a, null) : null, nq7Var.h, nq7Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    kr7.a(a2, z);
                }
                if (i2 >= 31) {
                    lr7.a(a2, false);
                }
                ir7.a(a2, bundle3);
                id9[] id9VarArr = nq7Var.c;
                if (id9VarArr != null) {
                    for (RemoteInput remoteInput : id9.a(id9VarArr)) {
                        ir7.b(a2, remoteInput);
                    }
                }
                arrayList.add(ir7.c(a2));
            }
            bundle.putParcelableArrayList("actions", arrayList);
        }
        if (!((ArrayList) this.c).isEmpty()) {
            ArrayList arrayList3 = (ArrayList) this.c;
            bundle.putParcelableArray("pages", (Parcelable[]) arrayList3.toArray(new Notification[arrayList3.size()]));
        }
        String str = (String) this.d;
        if (str != null) {
            bundle.putString("dismissalId", str);
        }
        String str2 = (String) this.e;
        if (str2 != null) {
            bundle.putString("bridgeTag", str2);
        }
        Bundle bundle4 = yq7Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            yq7Var.v = bundle4;
        }
        bundle4.putBundle("android.wearable.EXTENSIONS", bundle);
    }

    @Override // v79
    public final boolean q() {
        byte b = this.a;
        return false;
    }

    public final String r(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        try {
            String quote = Pattern.quote(str);
            Locale locale = Locale.US;
            Matcher matcher = Pattern.compile("(?x)(?:function\\s+" + quote + "|[{;,]\\s*" + quote + "\\s*=\\s*function|var\\s+" + quote + "\\s*=\\s*function)\\s*\\(([^)]*)\\)\\s*\\{([^}]+)\\}").matcher((String) this.c);
            if (matcher.find()) {
                String group = matcher.group();
                if (!arrayList.contains(group)) {
                    arrayList.add(group + ";");
                }
                h(matcher.group(2), matcher.group(1).split(","));
            }
        } catch (Exception e) {
            arrayList.clear();
            ed4.g(e, true);
        }
        return TextUtils.join("", arrayList);
    }

    public final void s(z2d z2dVar) {
        if (((z2d) this.c) != z2dVar) {
            return;
        }
        x2d x2dVar = (x2d) this.d;
        if (x2dVar != null) {
            hl.r(x2dVar);
            this.d = null;
        }
        x2d x2dVar2 = (x2d) this.e;
        if (x2dVar2 != null) {
            hl.r(x2dVar2);
            this.e = null;
        }
        synchronized (e3d.y) {
            e3d e3dVar = e3d.A;
            if (e3dVar != null) {
                e3dVar.q();
                e3d.A = null;
            }
        }
        this.c = null;
        z2dVar.c.run(-1L);
        L();
    }

    public final float t() {
        l7 l7Var = ((wrc) this.e).Y;
        if (l7Var == null) {
            return -1.0f;
        }
        if (l7Var.getLayout() != null) {
            return l7Var.getLayout().getHeight();
        }
        return 0.0f;
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                return ((yj3) this.e).toString();
            default:
                return super.toString();
        }
    }

    public final xv3 u() {
        ChatActivityEnterView chatActivityEnterView = ((wrc) this.e).b.a;
        long j = chatActivityEnterView.o7;
        if (j == 0) {
            return null;
        }
        if (chatActivityEnterView.Q6 != j) {
            chatActivityEnterView.Q6 = j;
            TLRPC.TL_availableEffect Z0 = ef7.s1(chatActivityEnterView.R).Z0(chatActivityEnterView.o7);
            chatActivityEnterView.R6 = Z0 != null ? bw3.g(Z0.emoticon) : null;
        }
        return chatActivityEnterView.R6;
    }

    public final boolean v(RectF rectF, boolean z) {
        char c;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        wrc wrcVar = (wrc) this.e;
        if (wrcVar.L != null) {
            ChatActivityEnterView chatActivityEnterView = wrcVar.b.a;
            rqa rqaVar = chatActivityEnterView.b2;
            RectF rectF2 = chatActivityEnterView.G4;
            if (rqaVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr3);
                rqaVar.getLocationInWindow(iArr4);
                float f2 = iArr3[0] - iArr4[0];
                float f3 = iArr3[1] - iArr4[1];
                if (z) {
                    rectF.set(f2 + 0.0f, 0.0f, (f2 + chatActivityEnterView.getWidth()) - 0.0f, f3);
                    if (rectF.width() > hl.M(80.0f)) {
                        c = 0;
                    }
                } else {
                    c = 0;
                    float width = (chatActivityEnterView.getWidth() + f2) - hl.M(64.0f);
                    if (chatActivityEnterView.D2 != null && !rectF2.isEmpty() && chatActivityEnterView.D2.getVisibility() == 0) {
                        chatActivityEnterView.D2.getLocationInWindow(new int[2]);
                        width = ((r6[0] - iArr4[0]) + rectF2.left) - hl.M(8.0f);
                    }
                    rectF.set(f2, 0.0f, width, f3);
                    if (rectF.width() <= hl.M(80.0f)) {
                        return false;
                    }
                }
                wrcVar.L.getLocationInWindow(iArr2);
                ((ViewGroup) this.d).getLocationInWindow(iArr);
                rectF.offset(iArr[c] - iArr2[c], iArr[1] - iArr2[1]);
                return true;
            }
        }
        return false;
    }

    public final float w() {
        cv1 cv1Var = ((wrc) this.e).b.a.E3;
        if (cv1Var == null) {
            return 0.0f;
        }
        if (cv1Var.T8 != null) {
            return cv1Var.d9 * 0.2f;
        }
        return cv1Var.Z8 * (cv1Var.b9 != null ? cv1Var.c9 : 1.0f);
    }

    public final float x() {
        wx1 wx1Var = ((wrc) this.e).b.a.F0;
        return wx1Var != null ? wx1Var.getTextSize() : hl.M(18.0f);
    }

    public final boolean y() {
        cv1 cv1Var = ((wrc) this.e).b.a.E3;
        return cv1Var == null || !cv1Var.x();
    }

    public final boolean z() {
        return DictationAsr.G() && DictationAsr.I().length > 0;
    }

    private final void E() {
    }

    private final void F() {
    }

    public /* synthetic */ a3d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ a3d(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public a3d(fy2 fy2Var, x83 x83Var, ki1 ki1Var) {
        this.a = (byte) 14;
        this.b = fy2Var;
        this.c = ki1Var;
        this.d = j0e.a(ConnectionsManager.DEFAULT_DATACENTER_ID, null, 6);
        this.e = new pdd((byte) 7);
        ix5 ix5Var = (ix5) fy2Var.c().get(sh5.c);
        if (ix5Var != null) {
            ix5Var.invokeOnCompletion(new ol7(x83Var, this, (byte) 1));
        }
    }

    public /* synthetic */ a3d(byte b, boolean z) {
        this.a = b;
    }

    public a3d(ag3 ag3Var) {
        this.a = (byte) 4;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = null;
        this.b = ag3Var;
    }

    public a3d(byte b) {
        this.a = b;
        switch (b) {
            case 8:
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.d = new ArrayList();
                this.e = new ArrayList();
                break;
            case 9:
            default:
                this.b = new ArrayDeque();
                break;
            case 10:
                this.b = new ArrayList();
                this.c = new ArrayList();
                break;
        }
    }

    public a3d(Context context) {
        this.a = (byte) 2;
        this.b = context != null ? context.getApplicationContext() : null;
        this.d = cj7.b;
        if (context == null) {
            this.e = rz.f;
        }
    }

    public a3d(t73 t73Var, z73 z73Var, m18 m18Var) {
        this.a = (byte) 11;
        this.b = t73Var;
        this.c = z73Var;
        this.d = m18Var;
    }

    public a3d(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = new SparseBooleanArray();
        this.c = new ps(0);
        int size = arrayList.size();
        int i = TLObject.FLAG_31;
        z08 z08Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            z08 z08Var2 = (z08) arrayList.get(i2);
            int i3 = z08Var2.e;
            if (i3 > i) {
                z08Var = z08Var2;
                i = i3;
            }
        }
        this.e = z08Var;
    }

    public a3d(String str) {
        this.a = (byte) 18;
        this.b = new ArrayList();
        this.d = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
        this.e = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
        this.c = str;
    }

    public a3d(yc9 yc9Var, nm7 nm7Var, wn4 wn4Var, nm7 nm7Var2) {
        Object obj;
        this.a = (byte) 9;
        if (yc9Var != null) {
            obj = sq5.q(yc9Var);
        } else {
            qq5 qq5Var = sq5.b;
            obj = yc9.e;
        }
        this.b = obj;
        this.c = nm7Var;
        this.d = wn4Var;
        this.e = nm7Var2;
    }

    public a3d(wrc wrcVar, ViewGroup viewGroup) {
        this.a = (byte) 17;
        this.e = wrcVar;
        this.d = viewGroup;
        this.b = new int[2];
        this.c = new int[2];
    }

    private final void m(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    private final void o(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
