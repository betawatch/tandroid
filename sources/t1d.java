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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class t1d implements iz8, w69, de9, jz8 {
    public static volatile t1d f;
    public static final c08 h = new c08();
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public t1d(File file) {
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
        ok6 ok6Var = (ok6) hashMap.get("content-type");
        String str = ok6Var == null ? null : (String) ok6Var.b.get("boundary");
        if (str != null) {
            int length = str.length() + 2;
            nk6 nk6Var = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                if (readLine.length() == length && readLine.substring(2).equals(str)) {
                    if (nk6Var != null) {
                        nk6Var.d = (jArr[0] - length) - 2;
                        arrayList.add(nk6Var);
                        ok6 ok6Var2 = (ok6) nk6Var.a.get("content-location");
                        hashMap2.put(ok6Var2 == null ? null : ok6Var2.a, nk6Var);
                    }
                    nk6Var = new nk6();
                    nk6Var.b = (File) this.b;
                    nk6Var.a.putAll(K(bufferedReader));
                    nk6Var.c = jArr[0];
                }
            }
            if (nk6Var != null && nk6Var.c != 0 && nk6Var.d != 0) {
                arrayList.add(nk6Var);
                ok6 ok6Var3 = (ok6) nk6Var.a.get("content-location");
                hashMap2.put(ok6Var3 != null ? ok6Var3.a : null, nk6Var);
            }
        }
        bufferedReader.close();
    }

    public static void g(String str, String str2, HashMap hashMap) {
        ok6 ok6Var = new ok6();
        String[] split = str2.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                int indexOf = trim.indexOf(61);
                if (i == 0 || indexOf < 0) {
                    ok6Var.a = trim;
                } else {
                    String trim2 = trim.substring(0, indexOf).trim();
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (trim3.length() >= 2 && trim3.charAt(0) == '\"' && trim3.charAt(trim3.length() - 1) == '\"') {
                        trim3 = ht2.n(1, 1, trim3);
                    }
                    ok6Var.b.put(trim2, trim3);
                }
            }
        }
        hashMap.put(str.trim().toLowerCase(), ok6Var);
    }

    public final void A(int i, String str, HashMap hashMap) {
        String trim = str.trim();
        if (TextUtils.isEmpty(trim)) {
            return;
        }
        if (trim.charAt(0) == '(') {
            Matcher matcher = p1d.A0.matcher(trim);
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
                throw new Exception(b10.i("Premature end of parens in ", trim));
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
                                    throw new Exception(te4.q("Premature left-side return of ", str5, " in ", trim));
                                }
                                B(matcher9.group(2), hashMap, zArr, i5);
                                if (zArr[0]) {
                                    throw new Exception(te4.q("Premature right-side return of ", str5, " in ", trim));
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
        Matcher matcher = p1d.y0.matcher(trim);
        if (matcher.find()) {
            trim = trim.substring(matcher.group(0).length());
        } else {
            Matcher matcher2 = p1d.z0.matcher(trim);
            if (matcher2.find()) {
                trim = trim.substring(matcher2.group(0).length());
                zArr[0] = true;
            }
        }
        A(i, trim, hashMap);
    }

    public final boolean C() {
        zv1 zv1Var = ((wqc) this.e).b.a.E3;
        if (zv1Var == null) {
            return false;
        }
        if (zv1Var.h9 != null) {
            return true;
        }
        Dialog visibleDialog = zv1Var.getVisibleDialog();
        return visibleDialog != null && visibleDialog.isShowing();
    }

    public final boolean D() {
        return ((ArrayList) this.d).isEmpty();
    }

    public final void G(float f2) {
        ChatActivityEnterView chatActivityEnterView = ((wqc) this.e).b.a;
        if (Math.abs(chatActivityEnterView.d6 - f2) >= 0.002f) {
            chatActivityEnterView.d6 = f2;
            if (chatActivityEnterView.D2 == null || Float.isNaN(f2)) {
                return;
            }
            chatActivityEnterView.D2.setAlpha(chatActivityEnterView.f6 * chatActivityEnterView.d6);
        }
    }

    public final void H(float f2, float f3) {
        oqc oqcVar;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        wqc wqcVar = (wqc) this.e;
        c cVar = wqcVar.b;
        oqc oqcVar2 = wqcVar.L;
        boolean z = (oqcVar2 == null || oqcVar2.R) ? false : true;
        if (Float.isNaN(f2) || (oqcVar = wqcVar.L) == null || (wqcVar.c == 0 && !z)) {
            cVar.g(Float.NaN, 0.0f);
            return;
        }
        oqcVar.getLocationInWindow(iArr2);
        ((ViewGroup) this.d).getLocationInWindow(iArr);
        cVar.g((f2 + iArr2[1]) - iArr[1], f3);
    }

    public final void I() {
        wqc wqcVar = (wqc) this.e;
        String trim = wqcVar.n.trim();
        if (trim.isEmpty()) {
            return;
        }
        Log.d("VoiceLive", "field: send " + trim.length() + " chars as text");
        wqcVar.n("field send");
        ChatActivityEnterView chatActivityEnterView = wqcVar.b.a;
        int i = ChatActivityEnterView.f8;
        chatActivityEnterView.R2(trim, new ow1(chatActivityEnterView, (byte) 21));
    }

    public final void J(float f2, float f3, float f4, float f5) {
        wqc wqcVar = (wqc) this.e;
        int[] iArr = wqcVar.f0;
        int[] iArr2 = wqcVar.e0;
        l7 l7Var = wqcVar.Y;
        if (l7Var == null || wqcVar.L == null) {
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
        wqcVar.L.getLocationInWindow(iArr2);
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
                            sb = te4.r(trim3);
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
        if (((s1d) this.c) == null) {
            s1d s1dVar = (s1d) ((ArrayDeque) this.b).pollFirst();
            this.c = s1dVar;
            if (s1dVar != null) {
                ?? r2 = 0;
                r2 = 0;
                r2 = 0;
                r2 = 0;
                q1d q1dVar = new q1d(this, s1dVar, r2);
                this.d = q1dVar;
                hm.d3(q1dVar, 10000L);
                yz8 yz8Var = s1dVar.b;
                String str = yz8Var.b;
                String str2 = yz8Var.f;
                r1d r1dVar = new r1d(this, s1dVar);
                gq9 k = x1d.k(str);
                byte[] f2 = x1d.f(str2);
                if (k != null && f2 != null) {
                    byte b = 1;
                    try {
                        z = j2d.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        fd4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (x1d.y) {
                            x1d x1dVar = x1d.A;
                            if (x1dVar != null) {
                                x1dVar.q();
                                x1d.A = null;
                            }
                            try {
                                x1d x1dVar2 = new x1d(k, str2, f2);
                                x1d.A = x1dVar2;
                                x1dVar2.x = r1dVar;
                                us usVar = us.f;
                                if (usVar != null) {
                                    usVar.d.add(x1dVar2);
                                }
                                x1dVar2.j.execute(new u1d(x1dVar2, b));
                                hm.c3(new u1d(x1dVar2, (byte) 2));
                                r2 = x1d.A.i.getLocalPort();
                            } catch (Exception e) {
                                fd4.g(e, true);
                                x1d x1dVar3 = x1d.A;
                                if (x1dVar3 != null) {
                                    x1dVar3.q();
                                    x1d.A = null;
                                }
                            }
                        }
                    }
                }
                s1dVar.d = r2;
                if (r2 == 0) {
                    s(s1dVar);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f2  */
    @Override // w69
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(View view, l79 l79Var, boolean z, boolean z2) {
        float f2;
        float f3;
        m79 m79Var;
        j79 k;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        m79 m79Var2;
        j79 k2;
        float f8;
        int i2;
        float f9;
        float f10 = 0.0f;
        switch (this.a) {
            case 12:
                zv1 zv1Var = (zv1) this.b;
                jg0 L6 = zv1Var.L6(((s67) this.c).e1(), true);
                if (L6 instanceof bd2) {
                    m79 m79Var3 = ((bd2) L6).O;
                    j79 k3 = m79Var3.k(l79Var);
                    if (k3 == null) {
                        f5 = 0.0f;
                        f2 = f10;
                        f3 = f5;
                        zv1Var.wb(L6, (s67) this.c, (x69) this.d, view, f2, f3, l79Var, false, (l79Var == null && l79Var.a) ? true : z, z2, false);
                        ((vk8) this.e).b(false);
                        break;
                    } else {
                        f10 = m79Var3.b + k3.w + (k3.z / 2.0f);
                        f4 = m79Var3.c + k3.x;
                        i = k3.A;
                    }
                } else if (!(L6 instanceof dm1) || (k = (m79Var = ((dm1) L6).F0).k(l79Var)) == null) {
                    f2 = 0.0f;
                    f3 = 0.0f;
                    zv1Var.wb(L6, (s67) this.c, (x69) this.d, view, f2, f3, l79Var, false, (l79Var == null && l79Var.a) ? true : z, z2, false);
                    ((vk8) this.e).b(false);
                } else {
                    f10 = m79Var.b + k.w + (k.z / 2.0f);
                    f4 = m79Var.c + k.x;
                    i = k.A;
                }
                f5 = (i / 2.0f) + f4;
                f2 = f10;
                f3 = f5;
                zv1Var.wb(L6, (s67) this.c, (x69) this.d, view, f2, f3, l79Var, false, (l79Var == null && l79Var.a) ? true : z, z2, false);
                ((vk8) this.e).b(false);
                break;
            default:
                zv1 zv1Var2 = (zv1) this.b;
                jg0 L62 = zv1Var2.L6(((s67) this.c).e1(), true);
                if (L62 instanceof bd2) {
                    m79 m79Var4 = ((bd2) L62).O;
                    j79 k4 = m79Var4.k(l79Var);
                    if (k4 == null) {
                        f9 = 0.0f;
                        f6 = f10;
                        f7 = f9;
                        zv1Var2.wb(L62, (s67) this.c, (x69) this.d, view, f6, f7, l79Var, false, (l79Var == null && l79Var.a) ? true : z, z2, false);
                        ((lwb) this.e).b(false);
                        break;
                    } else {
                        f10 = m79Var4.b + k4.w + (k4.z / 2.0f);
                        f8 = m79Var4.c + k4.x;
                        i2 = k4.A;
                    }
                } else if (!(L62 instanceof dm1) || (k2 = (m79Var2 = ((dm1) L62).F0).k(l79Var)) == null) {
                    f6 = 0.0f;
                    f7 = 0.0f;
                    zv1Var2.wb(L62, (s67) this.c, (x69) this.d, view, f6, f7, l79Var, false, (l79Var == null && l79Var.a) ? true : z, z2, false);
                    ((lwb) this.e).b(false);
                } else {
                    f10 = m79Var2.b + k2.w + (k2.z / 2.0f);
                    f8 = m79Var2.c + k2.x;
                    i2 = k2.A;
                }
                f9 = (i2 / 2.0f) + f8;
                f6 = f10;
                f7 = f9;
                zv1Var2.wb(L62, (s67) this.c, (x69) this.d, view, f6, f7, l79Var, false, (l79Var == null && l79Var.a) ? true : z, z2, false);
                ((lwb) this.e).b(false);
                break;
        }
    }

    @Override // w69
    public final boolean b() {
        byte b = this.a;
        return true;
    }

    @Override // w69
    public final boolean c() {
        byte b = this.a;
        return false;
    }

    public final Object clone() {
        switch (this.a) {
            case 10:
                t1d t1dVar = new t1d((byte) 10);
                t1dVar.b = new ArrayList((ArrayList) this.b);
                t1dVar.c = new ArrayList((ArrayList) this.c);
                t1dVar.d = (String) this.d;
                t1dVar.e = (String) this.e;
                return t1dVar;
            default:
                return super.clone();
        }
    }

    @Override // de9
    public final void d() {
        hm.d3(new xd9((zv1) this.b, (Activity) this.c, (wqb) this.d, (s67) this.e, (byte) 2), 200L);
    }

    public final void e(qp7 qp7Var) {
        ((ArrayList) this.b).add(qp7Var);
    }

    @Override // de9
    public final void f() {
        hm.d3(new fn1((zv1) this.b, (s67) this.e, (byte) 8), 200L);
    }

    @Override // jz8
    public final Object get() {
        switch (this.a) {
            case 5:
                return new lk4((oj4) ((a54) this.b).b, (uda) ((iz8) this.c).get(), (sy2) ((a54) this.d).b, (sda) ((iz8) this.e).get());
            default:
                return new nba((Executor) ((jz8) this.b).get(), (wu9) ((jz8) this.c).get(), (wn3) ((gq9) this.d).get(), (wu9) ((jz8) this.e).get());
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

    @Override // de9
    public final void i() {
        zv1 zv1Var = (zv1) this.b;
        zv1Var.showDialog(new jn8((e) zv1Var, 3, true));
    }

    @Override // w69
    public final void j(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
        byte b = this.a;
    }

    public final jm0 k(oqc oqcVar) {
        jm0 jm0Var;
        bm0 bm0Var;
        ChatActivityEnterView chatActivityEnterView = ((wqc) this.e).b.a;
        int i = ChatActivityEnterView.f8;
        db2 G0 = chatActivityEnterView.G0();
        lm0 lm0Var = chatActivityEnterView.K1;
        if (lm0Var == null || G0 == null || (jm0Var = G0.r) == null || (bm0Var = jm0Var.w) == null) {
            return null;
        }
        return lm0Var.c(oqcVar, bm0Var, false);
    }

    public final void l(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.d;
        canvas.clipRect(0, 0, i, hm.L(14.66f));
        RectF rectF = hm.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, hm.L(14.66f));
        canvas.saveLayerAlpha(rectF, op7.d4, 31);
        if (nd6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int L = i - hm.L(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            yg3 yg3Var = (yg3) arrayList.get(i2);
            L = um8.B(4.0f, yg3Var.g, L);
            if (L < 0) {
                break;
            }
            if (nd6.a0) {
                canvas.translate(-yg3Var.g, 0.0f);
                yg3Var.a(canvas);
                canvas.translate(-hm.L(4.0f), 0.0f);
            } else {
                yg3Var.a(canvas);
                canvas.translate(hm.L(4.0f) + yg3Var.g, 0.0f);
            }
            i2++;
        }
        if (i2 < arrayList.size()) {
            int size = arrayList.size() - i2;
            yg3 yg3Var2 = (yg3) this.e;
            if (yg3Var2 == null || yg3Var2.a != size) {
                xg3 xg3Var = (xg3) this.b;
                yg3 yg3Var3 = new yg3();
                yg3Var3.a = size;
                qnb qnbVar = new qnb(mk9.k(size, "+"), 10.0f, hm.o());
                qnbVar.q(xg3Var);
                yg3Var3.c = qnbVar;
                int L2 = hm.L(9.32f);
                qnb qnbVar2 = yg3Var3.c;
                yg3Var3.g = L2 + ((int) qnbVar2.c);
                qnbVar2.h();
                int i3 = brb.n8;
                yg3Var3.f = i3;
                yg3Var3.e = true;
                yg3Var3.d = brb.w0(null, i3, false);
                this.e = yg3Var3;
                yg3Var2 = yg3Var3;
            }
            if (nd6.a0) {
                canvas.translate(-yg3Var2.g, 0.0f);
                ((yg3) this.e).a(canvas);
                canvas.translate(-hm.L(4.0f), 0.0f);
            } else {
                yg3Var2.a(canvas);
                canvas.translate(hm.L(4.0f) + ((yg3) this.e).g, 0.0f);
            }
        }
        canvas.restore();
    }

    @Override // w69
    public final void m() {
        byte b = this.a;
    }

    @Override // w69
    public final boolean n() {
        byte b = this.a;
        return false;
    }

    public final void q(bq7 bq7Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.b).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.b).size());
            ArrayList arrayList2 = (ArrayList) this.b;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                qp7 qp7Var = (qp7) obj;
                IconCompat a = qp7Var.a();
                boolean z = qp7Var.d;
                Bundle bundle2 = qp7Var.a;
                Notification.Action.Builder a2 = mq7.a(a != null ? tse.a(a, null) : null, qp7Var.h, qp7Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    nq7.a(a2, z);
                }
                if (i2 >= 31) {
                    oq7.a(a2, false);
                }
                lq7.a(a2, bundle3);
                lc9[] lc9VarArr = qp7Var.c;
                if (lc9VarArr != null) {
                    for (RemoteInput remoteInput : lc9.a(lc9VarArr)) {
                        lq7.b(a2, remoteInput);
                    }
                }
                arrayList.add(lq7.c(a2));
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
        Bundle bundle4 = bq7Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            bq7Var.v = bundle4;
        }
        bundle4.putBundle("android.wearable.EXTENSIONS", bundle);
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
            fd4.g(e, true);
        }
        return TextUtils.join("", arrayList);
    }

    public final void s(s1d s1dVar) {
        if (((s1d) this.c) != s1dVar) {
            return;
        }
        q1d q1dVar = (q1d) this.d;
        if (q1dVar != null) {
            hm.r(q1dVar);
            this.d = null;
        }
        q1d q1dVar2 = (q1d) this.e;
        if (q1dVar2 != null) {
            hm.r(q1dVar2);
            this.e = null;
        }
        synchronized (x1d.y) {
            x1d x1dVar = x1d.A;
            if (x1dVar != null) {
                x1dVar.q();
                x1d.A = null;
            }
        }
        this.c = null;
        s1dVar.c.run(-1L);
        L();
    }

    public final float t() {
        l7 l7Var = ((wqc) this.e).Y;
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
                return ((tk3) this.e).toString();
            default:
                return super.toString();
        }
    }

    public final qw3 u() {
        ChatActivityEnterView chatActivityEnterView = ((wqc) this.e).b.a;
        long j = chatActivityEnterView.w7;
        if (j == 0) {
            return null;
        }
        if (chatActivityEnterView.Q6 != j) {
            chatActivityEnterView.Q6 = j;
            TLRPC.TL_availableEffect a1 = ye7.t1(chatActivityEnterView.R).a1(chatActivityEnterView.w7);
            chatActivityEnterView.R6 = a1 != null ? uw3.g(a1.emoticon) : null;
        }
        return chatActivityEnterView.R6;
    }

    public final boolean v(RectF rectF, boolean z) {
        char c;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        wqc wqcVar = (wqc) this.e;
        if (wqcVar.L != null) {
            ChatActivityEnterView chatActivityEnterView = wqcVar.b.a;
            rpa rpaVar = chatActivityEnterView.b2;
            RectF rectF2 = chatActivityEnterView.G4;
            if (rpaVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr3);
                rpaVar.getLocationInWindow(iArr4);
                float f2 = iArr3[0] - iArr4[0];
                float f3 = iArr3[1] - iArr4[1];
                if (z) {
                    rectF.set(f2 + 0.0f, 0.0f, (f2 + chatActivityEnterView.getWidth()) - 0.0f, f3);
                    if (rectF.width() > hm.L(80.0f)) {
                        c = 0;
                    }
                } else {
                    c = 0;
                    float width = (chatActivityEnterView.getWidth() + f2) - hm.L(64.0f);
                    if (chatActivityEnterView.D2 != null && !rectF2.isEmpty() && chatActivityEnterView.D2.getVisibility() == 0) {
                        chatActivityEnterView.D2.getLocationInWindow(new int[2]);
                        width = ((r6[0] - iArr4[0]) + rectF2.left) - hm.L(8.0f);
                    }
                    rectF.set(f2, 0.0f, width, f3);
                    if (rectF.width() <= hm.L(80.0f)) {
                        return false;
                    }
                }
                wqcVar.L.getLocationInWindow(iArr2);
                ((ViewGroup) this.d).getLocationInWindow(iArr);
                rectF.offset(iArr[c] - iArr2[c], iArr[1] - iArr2[1]);
                return true;
            }
        }
        return false;
    }

    public final float w() {
        zv1 zv1Var = ((wqc) this.e).b.a.E3;
        if (zv1Var == null) {
            return 0.0f;
        }
        if (zv1Var.S8 != null) {
            return zv1Var.c9 * 0.2f;
        }
        return zv1Var.Y8 * (zv1Var.a9 != null ? zv1Var.b9 : 1.0f);
    }

    public final float x() {
        ty1 ty1Var = ((wqc) this.e).b.a.F0;
        return ty1Var != null ? ty1Var.getTextSize() : hm.L(18.0f);
    }

    public final boolean y() {
        zv1 zv1Var = ((wqc) this.e).b.a.E3;
        return zv1Var == null || !zv1Var.x();
    }

    public final boolean z() {
        return DictationAsr.G() && DictationAsr.I().length > 0;
    }

    private final void E() {
    }

    private final void F() {
    }

    public /* synthetic */ t1d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ t1d(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public t1d(az2 az2Var, t93 t93Var, ij1 ij1Var) {
        this.a = (byte) 14;
        this.b = az2Var;
        this.c = ij1Var;
        this.d = xyd.a(ConnectionsManager.DEFAULT_DATACENTER_ID, null, 6);
        this.e = new jcd((byte) 7);
        ax5 ax5Var = (ax5) az2Var.c().get(jh5.c);
        if (ax5Var != null) {
            ax5Var.invokeOnCompletion(new hl7(t93Var, this, (byte) 1));
        }
    }

    public /* synthetic */ t1d(byte b, boolean z) {
        this.a = b;
    }

    public t1d(xg3 xg3Var) {
        this.a = (byte) 4;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = null;
        this.b = xg3Var;
    }

    public t1d(byte b) {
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

    public t1d(Context context) {
        this.a = (byte) 2;
        this.b = context != null ? context.getApplicationContext() : null;
        this.d = vi7.b;
        if (context == null) {
            this.e = r00.f;
        }
    }

    public t1d(p83 p83Var, v83 v83Var, r08 r08Var) {
        this.a = (byte) 11;
        this.b = p83Var;
        this.c = v83Var;
        this.d = r08Var;
    }

    public t1d(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = new SparseBooleanArray();
        this.c = new qt(0);
        int size = arrayList.size();
        int i = TLObject.FLAG_31;
        e08 e08Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            e08 e08Var2 = (e08) arrayList.get(i2);
            int i3 = e08Var2.e;
            if (i3 > i) {
                e08Var = e08Var2;
                i = i3;
            }
        }
        this.e = e08Var;
    }

    public t1d(String str) {
        this.a = (byte) 18;
        this.b = new ArrayList();
        this.d = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
        this.e = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
        this.c = str;
    }

    public t1d(bc9 bc9Var, gm7 gm7Var, do4 do4Var, gm7 gm7Var2) {
        Object obj;
        this.a = (byte) 9;
        if (bc9Var != null) {
            obj = kq5.q(bc9Var);
        } else {
            iq5 iq5Var = kq5.b;
            obj = bc9.e;
        }
        this.b = obj;
        this.c = gm7Var;
        this.d = do4Var;
        this.e = gm7Var2;
    }

    public t1d(wqc wqcVar, ViewGroup viewGroup) {
        this.a = (byte) 17;
        this.e = wqcVar;
        this.d = viewGroup;
        this.b = new int[2];
        this.c = new int[2];
    }

    private final void o(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    private final void p(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
