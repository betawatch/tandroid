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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class i1d implements zy8, p69, sd9, az8 {
    public static volatile i1d f;
    public static final qz7 h = new qz7();
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public i1d(File file) {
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
        tj6 tj6Var = (tj6) hashMap.get("content-type");
        String str = tj6Var == null ? null : (String) tj6Var.b.get("boundary");
        if (str != null) {
            int length = str.length() + 2;
            sj6 sj6Var = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                if (readLine.length() == length && readLine.substring(2).equals(str)) {
                    if (sj6Var != null) {
                        sj6Var.d = (jArr[0] - length) - 2;
                        arrayList.add(sj6Var);
                        tj6 tj6Var2 = (tj6) sj6Var.a.get("content-location");
                        hashMap2.put(tj6Var2 == null ? null : tj6Var2.a, sj6Var);
                    }
                    sj6Var = new sj6();
                    sj6Var.b = (File) this.b;
                    sj6Var.a.putAll(K(bufferedReader));
                    sj6Var.c = jArr[0];
                }
            }
            if (sj6Var != null && sj6Var.c != 0 && sj6Var.d != 0) {
                arrayList.add(sj6Var);
                tj6 tj6Var3 = (tj6) sj6Var.a.get("content-location");
                hashMap2.put(tj6Var3 != null ? tj6Var3.a : null, sj6Var);
            }
        }
        bufferedReader.close();
    }

    public static void g(String str, String str2, HashMap hashMap) {
        tj6 tj6Var = new tj6();
        String[] split = str2.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                int indexOf = trim.indexOf(61);
                if (i == 0 || indexOf < 0) {
                    tj6Var.a = trim;
                } else {
                    String trim2 = trim.substring(0, indexOf).trim();
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (trim3.length() >= 2 && trim3.charAt(0) == '\"' && trim3.charAt(trim3.length() - 1) == '\"') {
                        trim3 = ks2.n(1, 1, trim3);
                    }
                    tj6Var.b.put(trim2, trim3);
                }
            }
        }
        hashMap.put(str.trim().toLowerCase(), tj6Var);
    }

    public final void A(int i, String str, HashMap hashMap) {
        String trim = str.trim();
        if (TextUtils.isEmpty(trim)) {
            return;
        }
        if (trim.charAt(0) == '(') {
            Matcher matcher = e1d.A0.matcher(trim);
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
                                    throw new Exception(me4.q("Premature left-side return of ", str5, " in ", trim));
                                }
                                B(matcher9.group(2), hashMap, zArr, i5);
                                if (zArr[0]) {
                                    throw new Exception(me4.q("Premature right-side return of ", str5, " in ", trim));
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
        Matcher matcher = e1d.y0.matcher(trim);
        if (matcher.find()) {
            trim = trim.substring(matcher.group(0).length());
        } else {
            Matcher matcher2 = e1d.z0.matcher(trim);
            if (matcher2.find()) {
                trim = trim.substring(matcher2.group(0).length());
                zArr[0] = true;
            }
        }
        A(i, trim, hashMap);
    }

    public final boolean C() {
        cv1 cv1Var = ((mqc) this.e).b.a.E3;
        if (cv1Var == null) {
            return false;
        }
        if (cv1Var.h9 != null) {
            return true;
        }
        Dialog visibleDialog = cv1Var.getVisibleDialog();
        return visibleDialog != null && visibleDialog.isShowing();
    }

    public final boolean D() {
        return ((ArrayList) this.d).isEmpty();
    }

    public final void G(float f2) {
        ChatActivityEnterView chatActivityEnterView = ((mqc) this.e).b.a;
        if (Math.abs(chatActivityEnterView.d6 - f2) >= 0.002f) {
            chatActivityEnterView.d6 = f2;
            if (chatActivityEnterView.D2 == null || Float.isNaN(f2)) {
                return;
            }
            chatActivityEnterView.D2.setAlpha(chatActivityEnterView.f6 * chatActivityEnterView.d6);
        }
    }

    public final void H(float f2, float f3) {
        eqc eqcVar;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        mqc mqcVar = (mqc) this.e;
        c cVar = mqcVar.b;
        eqc eqcVar2 = mqcVar.L;
        boolean z = (eqcVar2 == null || eqcVar2.R) ? false : true;
        if (Float.isNaN(f2) || (eqcVar = mqcVar.L) == null || (mqcVar.c == 0 && !z)) {
            cVar.g(Float.NaN, 0.0f);
            return;
        }
        eqcVar.getLocationInWindow(iArr2);
        ((ViewGroup) this.d).getLocationInWindow(iArr);
        cVar.g((f2 + iArr2[1]) - iArr[1], f3);
    }

    public final void I() {
        mqc mqcVar = (mqc) this.e;
        String trim = mqcVar.n.trim();
        if (trim.isEmpty()) {
            return;
        }
        Log.d("VoiceLive", "field: send " + trim.length() + " chars as text");
        mqcVar.n("field send");
        ChatActivityEnterView chatActivityEnterView = mqcVar.b.a;
        int i = ChatActivityEnterView.X7;
        chatActivityEnterView.N2(trim, new pv1(chatActivityEnterView, (byte) 21));
    }

    public final void J(float f2, float f3, float f4, float f5) {
        mqc mqcVar = (mqc) this.e;
        int[] iArr = mqcVar.f0;
        int[] iArr2 = mqcVar.e0;
        l7 l7Var = mqcVar.Y;
        if (l7Var == null || mqcVar.L == null) {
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
        mqcVar.L.getLocationInWindow(iArr2);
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
                            sb = me4.r(trim3);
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
        if (((h1d) this.c) == null) {
            h1d h1dVar = (h1d) ((ArrayDeque) this.b).pollFirst();
            this.c = h1dVar;
            if (h1dVar != null) {
                ?? r2 = 0;
                r2 = 0;
                r2 = 0;
                r2 = 0;
                f1d f1dVar = new f1d(this, h1dVar, r2);
                this.d = f1dVar;
                gl.e3(f1dVar, 10000L);
                pz8 pz8Var = h1dVar.b;
                String str = pz8Var.b;
                String str2 = pz8Var.f;
                g1d g1dVar = new g1d(this, h1dVar);
                uq9 k = m1d.k(str);
                byte[] f2 = m1d.f(str2);
                if (k != null && f2 != null) {
                    byte b = 1;
                    try {
                        z = z1d.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        yc4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (m1d.y) {
                            m1d m1dVar = m1d.A;
                            if (m1dVar != null) {
                                m1dVar.q();
                                m1d.A = null;
                            }
                            try {
                                m1d m1dVar2 = new m1d(k, str2, f2);
                                m1d.A = m1dVar2;
                                m1dVar2.x = g1dVar;
                                ur urVar = ur.f;
                                if (urVar != null) {
                                    urVar.d.add(m1dVar2);
                                }
                                m1dVar2.j.execute(new j1d(m1dVar2, b));
                                gl.d3(new j1d(m1dVar2, (byte) 2));
                                r2 = m1d.A.i.getLocalPort();
                            } catch (Exception e) {
                                yc4.g(e, true);
                                m1d m1dVar3 = m1d.A;
                                if (m1dVar3 != null) {
                                    m1dVar3.q();
                                    m1d.A = null;
                                }
                            }
                        }
                    }
                }
                h1dVar.d = r2;
                if (r2 == 0) {
                    s(h1dVar);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f2  */
    @Override // p69
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(View view, e79 e79Var, boolean z, boolean z2) {
        float f2;
        float f3;
        f79 f79Var;
        c79 k;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        f79 f79Var2;
        c79 k2;
        float f8;
        int i2;
        float f9;
        float f10 = 0.0f;
        switch (this.a) {
            case 12:
                cv1 cv1Var = (cv1) this.b;
                jf0 K6 = cv1Var.K6(((y57) this.c).e1(), true);
                if (K6 instanceof ec2) {
                    f79 f79Var3 = ((ec2) K6).O;
                    c79 k3 = f79Var3.k(e79Var);
                    if (k3 == null) {
                        f5 = 0.0f;
                        f2 = f10;
                        f3 = f5;
                        cv1Var.vb(K6, (y57) this.c, (q69) this.d, view, f2, f3, e79Var, false, (e79Var == null && e79Var.a) ? true : z, z2, false);
                        ((lk8) this.e).b(false);
                        break;
                    } else {
                        f10 = f79Var3.b + k3.w + (k3.z / 2.0f);
                        f4 = f79Var3.c + k3.x;
                        i = k3.A;
                    }
                } else if (!(K6 instanceof fl1) || (k = (f79Var = ((fl1) K6).F0).k(e79Var)) == null) {
                    f2 = 0.0f;
                    f3 = 0.0f;
                    cv1Var.vb(K6, (y57) this.c, (q69) this.d, view, f2, f3, e79Var, false, (e79Var == null && e79Var.a) ? true : z, z2, false);
                    ((lk8) this.e).b(false);
                } else {
                    f10 = f79Var.b + k.w + (k.z / 2.0f);
                    f4 = f79Var.c + k.x;
                    i = k.A;
                }
                f5 = (i / 2.0f) + f4;
                f2 = f10;
                f3 = f5;
                cv1Var.vb(K6, (y57) this.c, (q69) this.d, view, f2, f3, e79Var, false, (e79Var == null && e79Var.a) ? true : z, z2, false);
                ((lk8) this.e).b(false);
                break;
            default:
                cv1 cv1Var2 = (cv1) this.b;
                jf0 K62 = cv1Var2.K6(((y57) this.c).e1(), true);
                if (K62 instanceof ec2) {
                    f79 f79Var4 = ((ec2) K62).O;
                    c79 k4 = f79Var4.k(e79Var);
                    if (k4 == null) {
                        f9 = 0.0f;
                        f6 = f10;
                        f7 = f9;
                        cv1Var2.vb(K62, (y57) this.c, (q69) this.d, view, f6, f7, e79Var, false, (e79Var == null && e79Var.a) ? true : z, z2, false);
                        ((bwb) this.e).b(false);
                        break;
                    } else {
                        f10 = f79Var4.b + k4.w + (k4.z / 2.0f);
                        f8 = f79Var4.c + k4.x;
                        i2 = k4.A;
                    }
                } else if (!(K62 instanceof fl1) || (k2 = (f79Var2 = ((fl1) K62).F0).k(e79Var)) == null) {
                    f6 = 0.0f;
                    f7 = 0.0f;
                    cv1Var2.vb(K62, (y57) this.c, (q69) this.d, view, f6, f7, e79Var, false, (e79Var == null && e79Var.a) ? true : z, z2, false);
                    ((bwb) this.e).b(false);
                } else {
                    f10 = f79Var2.b + k2.w + (k2.z / 2.0f);
                    f8 = f79Var2.c + k2.x;
                    i2 = k2.A;
                }
                f9 = (i2 / 2.0f) + f8;
                f6 = f10;
                f7 = f9;
                cv1Var2.vb(K62, (y57) this.c, (q69) this.d, view, f6, f7, e79Var, false, (e79Var == null && e79Var.a) ? true : z, z2, false);
                ((bwb) this.e).b(false);
                break;
        }
    }

    @Override // p69
    public final boolean b() {
        byte b = this.a;
        return true;
    }

    @Override // p69
    public final boolean c() {
        byte b = this.a;
        return false;
    }

    public final Object clone() {
        switch (this.a) {
            case 10:
                i1d i1dVar = new i1d((byte) 10);
                i1dVar.b = new ArrayList((ArrayList) this.b);
                i1dVar.c = new ArrayList((ArrayList) this.c);
                i1dVar.d = (String) this.d;
                i1dVar.e = (String) this.e;
                return i1dVar;
            default:
                return super.clone();
        }
    }

    @Override // sd9
    public final void d() {
        gl.e3(new md9((cv1) this.b, (Activity) this.c, (kqb) this.d, (y57) this.e, (byte) 2), 200L);
    }

    public final void e(gp7 gp7Var) {
        ((ArrayList) this.b).add(gp7Var);
    }

    @Override // sd9
    public final void f() {
        gl.e3(new hm1((cv1) this.b, (y57) this.e, (byte) 8), 200L);
    }

    @Override // az8
    public final Object get() {
        switch (this.a) {
            case 5:
                return new dk4((gj4) ((jj3) this.b).b, (oda) ((zy8) this.c).get(), (vx2) ((jj3) this.d).b, (mda) ((zy8) this.e).get());
            default:
                return new hba((Executor) ((az8) this.b).get(), (mu9) ((az8) this.c).get(), (zm3) ((uq9) this.d).get(), (mu9) ((az8) this.e).get());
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

    @Override // sd9
    public final void i() {
        cv1 cv1Var = (cv1) this.b;
        cv1Var.showDialog(new an8((e) cv1Var, 3, true));
    }

    @Override // p69
    public final void j(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
        byte b = this.a;
    }

    @Override // p69
    public final void k() {
        byte b = this.a;
    }

    public final jl0 l(eqc eqcVar) {
        jl0 jl0Var;
        bl0 bl0Var;
        ChatActivityEnterView chatActivityEnterView = ((mqc) this.e).b.a;
        int i = ChatActivityEnterView.X7;
        ga2 G0 = chatActivityEnterView.G0();
        ll0 ll0Var = chatActivityEnterView.K1;
        if (ll0Var == null || G0 == null || (jl0Var = G0.r) == null || (bl0Var = jl0Var.w) == null) {
            return null;
        }
        return ll0Var.c(eqcVar, bl0Var, false);
    }

    public final void m(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.d;
        canvas.clipRect(0, 0, i, gl.M(14.66f));
        RectF rectF = gl.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, gl.M(14.66f));
        canvas.saveLayerAlpha(rectF, ep7.d4, 31);
        if (sc6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int M = i - gl.M(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            yf3 yf3Var = (yf3) arrayList.get(i2);
            M = km8.B(4.0f, yf3Var.g, M);
            if (M < 0) {
                break;
            }
            if (sc6.a0) {
                canvas.translate(-yf3Var.g, 0.0f);
                yf3Var.a(canvas);
                canvas.translate(-gl.M(4.0f), 0.0f);
            } else {
                yf3Var.a(canvas);
                canvas.translate(gl.M(4.0f) + yf3Var.g, 0.0f);
            }
            i2++;
        }
        if (i2 < arrayList.size()) {
            int size = arrayList.size() - i2;
            yf3 yf3Var2 = (yf3) this.e;
            if (yf3Var2 == null || yf3Var2.a != size) {
                xf3 xf3Var = (xf3) this.b;
                yf3 yf3Var3 = new yf3();
                yf3Var3.a = size;
                enb enbVar = new enb(ck9.k(size, "+"), 10.0f, gl.o());
                enbVar.q(xf3Var);
                yf3Var3.c = enbVar;
                int M2 = gl.M(9.32f);
                enb enbVar2 = yf3Var3.c;
                yf3Var3.g = M2 + ((int) enbVar2.c);
                enbVar2.h();
                int i3 = pqb.n8;
                yf3Var3.f = i3;
                yf3Var3.e = true;
                yf3Var3.d = pqb.w0(null, i3, false);
                this.e = yf3Var3;
                yf3Var2 = yf3Var3;
            }
            if (sc6.a0) {
                canvas.translate(-yf3Var2.g, 0.0f);
                ((yf3) this.e).a(canvas);
                canvas.translate(-gl.M(4.0f), 0.0f);
            } else {
                yf3Var2.a(canvas);
                canvas.translate(gl.M(4.0f) + ((yf3) this.e).g, 0.0f);
            }
        }
        canvas.restore();
    }

    @Override // p69
    public final boolean n() {
        byte b = this.a;
        return false;
    }

    public final void q(rp7 rp7Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.b).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.b).size());
            ArrayList arrayList2 = (ArrayList) this.b;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                gp7 gp7Var = (gp7) obj;
                IconCompat a = gp7Var.a();
                boolean z = gp7Var.d;
                Bundle bundle2 = gp7Var.a;
                Notification.Action.Builder a2 = cq7.a(a != null ? gse.a(a, null) : null, gp7Var.h, gp7Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    dq7.a(a2, z);
                }
                if (i2 >= 31) {
                    eq7.a(a2, false);
                }
                bq7.a(a2, bundle3);
                bc9[] bc9VarArr = gp7Var.c;
                if (bc9VarArr != null) {
                    for (RemoteInput remoteInput : bc9.a(bc9VarArr)) {
                        bq7.b(a2, remoteInput);
                    }
                }
                arrayList.add(bq7.c(a2));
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
        Bundle bundle4 = rp7Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            rp7Var.v = bundle4;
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
            yc4.g(e, true);
        }
        return TextUtils.join("", arrayList);
    }

    public final void s(h1d h1dVar) {
        if (((h1d) this.c) != h1dVar) {
            return;
        }
        f1d f1dVar = (f1d) this.d;
        if (f1dVar != null) {
            gl.r(f1dVar);
            this.d = null;
        }
        f1d f1dVar2 = (f1d) this.e;
        if (f1dVar2 != null) {
            gl.r(f1dVar2);
            this.e = null;
        }
        synchronized (m1d.y) {
            m1d m1dVar = m1d.A;
            if (m1dVar != null) {
                m1dVar.q();
                m1d.A = null;
            }
        }
        this.c = null;
        h1dVar.c.run(-1L);
        L();
    }

    public final float t() {
        l7 l7Var = ((mqc) this.e).Y;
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
                return ((ui4) this.e).toString();
            default:
                return super.toString();
        }
    }

    public final uv3 u() {
        ChatActivityEnterView chatActivityEnterView = ((mqc) this.e).b.a;
        long j = chatActivityEnterView.o7;
        if (j == 0) {
            return null;
        }
        if (chatActivityEnterView.Q6 != j) {
            chatActivityEnterView.Q6 = j;
            TLRPC.TL_availableEffect Z0 = ce7.s1(chatActivityEnterView.R).Z0(chatActivityEnterView.o7);
            chatActivityEnterView.R6 = Z0 != null ? yv3.g(Z0.emoticon) : null;
        }
        return chatActivityEnterView.R6;
    }

    public final boolean v(RectF rectF, boolean z) {
        char c;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        mqc mqcVar = (mqc) this.e;
        if (mqcVar.L != null) {
            ChatActivityEnterView chatActivityEnterView = mqcVar.b.a;
            jpa jpaVar = chatActivityEnterView.b2;
            RectF rectF2 = chatActivityEnterView.G4;
            if (jpaVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr3);
                jpaVar.getLocationInWindow(iArr4);
                float f2 = iArr3[0] - iArr4[0];
                float f3 = iArr3[1] - iArr4[1];
                if (z) {
                    rectF.set(f2 + 0.0f, 0.0f, (f2 + chatActivityEnterView.getWidth()) - 0.0f, f3);
                    if (rectF.width() > gl.M(80.0f)) {
                        c = 0;
                    }
                } else {
                    c = 0;
                    float width = (chatActivityEnterView.getWidth() + f2) - gl.M(64.0f);
                    if (chatActivityEnterView.D2 != null && !rectF2.isEmpty() && chatActivityEnterView.D2.getVisibility() == 0) {
                        chatActivityEnterView.D2.getLocationInWindow(new int[2]);
                        width = ((r6[0] - iArr4[0]) + rectF2.left) - gl.M(8.0f);
                    }
                    rectF.set(f2, 0.0f, width, f3);
                    if (rectF.width() <= gl.M(80.0f)) {
                        return false;
                    }
                }
                mqcVar.L.getLocationInWindow(iArr2);
                ((ViewGroup) this.d).getLocationInWindow(iArr);
                rectF.offset(iArr[c] - iArr2[c], iArr[1] - iArr2[1]);
                return true;
            }
        }
        return false;
    }

    public final float w() {
        cv1 cv1Var = ((mqc) this.e).b.a.E3;
        if (cv1Var == null) {
            return 0.0f;
        }
        if (cv1Var.S8 != null) {
            return cv1Var.c9 * 0.2f;
        }
        return cv1Var.Y8 * (cv1Var.a9 != null ? cv1Var.b9 : 1.0f);
    }

    public final float x() {
        wx1 wx1Var = ((mqc) this.e).b.a.F0;
        return wx1Var != null ? wx1Var.getTextSize() : gl.M(18.0f);
    }

    public final boolean y() {
        cv1 cv1Var = ((mqc) this.e).b.a.E3;
        return cv1Var == null || !cv1Var.y();
    }

    public final boolean z() {
        return DictationAsr.G() && DictationAsr.I().length > 0;
    }

    private final void E() {
    }

    private final void F() {
    }

    public /* synthetic */ i1d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ i1d(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public i1d(dy2 dy2Var, u83 u83Var, ki1 ki1Var) {
        this.a = (byte) 14;
        this.b = dy2Var;
        this.c = ki1Var;
        this.d = jyd.a(ConnectionsManager.DEFAULT_DATACENTER_ID, null, 6);
        this.e = new wbd((byte) 7);
        fw5 fw5Var = (fw5) dy2Var.c().get(og5.c);
        if (fw5Var != null) {
            fw5Var.invokeOnCompletion(new mk7(u83Var, this, (byte) 1));
        }
    }

    public /* synthetic */ i1d(byte b, boolean z) {
        this.a = b;
    }

    public i1d(xf3 xf3Var) {
        this.a = (byte) 4;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = null;
        this.b = xf3Var;
    }

    public i1d(byte b) {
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

    public i1d(Context context) {
        this.a = (byte) 2;
        this.b = context != null ? context.getApplicationContext() : null;
        this.d = zh7.b;
        if (context == null) {
            this.e = rz.f;
        }
    }

    public i1d(q73 q73Var, w73 w73Var, f08 f08Var) {
        this.a = (byte) 11;
        this.b = q73Var;
        this.c = w73Var;
        this.d = f08Var;
    }

    public i1d(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = new SparseBooleanArray();
        this.c = new ps(0);
        int size = arrayList.size();
        int i = TLObject.FLAG_31;
        sz7 sz7Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            sz7 sz7Var2 = (sz7) arrayList.get(i2);
            int i3 = sz7Var2.e;
            if (i3 > i) {
                sz7Var = sz7Var2;
                i = i3;
            }
        }
        this.e = sz7Var;
    }

    public i1d(String str) {
        this.a = (byte) 18;
        this.b = new ArrayList();
        this.d = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
        this.e = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
        this.c = str;
    }

    public i1d(rb9 rb9Var, ll7 ll7Var, rn4 rn4Var, ll7 ll7Var2) {
        Object obj;
        this.a = (byte) 9;
        if (rb9Var != null) {
            obj = op5.q(rb9Var);
        } else {
            mp5 mp5Var = op5.b;
            obj = rb9.e;
        }
        this.b = obj;
        this.c = ll7Var;
        this.d = rn4Var;
        this.e = ll7Var2;
    }

    public i1d(mqc mqcVar, ViewGroup viewGroup) {
        this.a = (byte) 17;
        this.e = mqcVar;
        this.d = viewGroup;
        this.b = new int[2];
        this.c = new int[2];
    }

    private final void o(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    private final void p(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
