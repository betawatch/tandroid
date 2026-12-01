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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class d4d implements l19, x89, dg9, m19 {
    public static volatile d4d f;
    public static final b28 h = new b28();
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public d4d(File file) {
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
        vl6 vl6Var = (vl6) hashMap.get("content-type");
        String str = vl6Var == null ? null : (String) vl6Var.b.get("boundary");
        if (str != null) {
            int length = str.length() + 2;
            ul6 ul6Var = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                if (readLine.length() == length && readLine.substring(2).equals(str)) {
                    if (ul6Var != null) {
                        ul6Var.d = (jArr[0] - length) - 2;
                        arrayList.add(ul6Var);
                        vl6 vl6Var2 = (vl6) ul6Var.a.get("content-location");
                        hashMap2.put(vl6Var2 == null ? null : vl6Var2.a, ul6Var);
                    }
                    ul6Var = new ul6();
                    ul6Var.b = (File) this.b;
                    ul6Var.a.putAll(K(bufferedReader));
                    ul6Var.c = jArr[0];
                }
            }
            if (ul6Var != null && ul6Var.c != 0 && ul6Var.d != 0) {
                arrayList.add(ul6Var);
                vl6 vl6Var3 = (vl6) ul6Var.a.get("content-location");
                hashMap2.put(vl6Var3 != null ? vl6Var3.a : null, ul6Var);
            }
        }
        bufferedReader.close();
    }

    public static void b(String str, String str2, HashMap hashMap) {
        vl6 vl6Var = new vl6();
        String[] split = str2.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                int indexOf = trim.indexOf(61);
                if (i == 0 || indexOf < 0) {
                    vl6Var.a = trim;
                } else {
                    String trim2 = trim.substring(0, indexOf).trim();
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (trim3.length() >= 2 && trim3.charAt(0) == '\"' && trim3.charAt(trim3.length() - 1) == '\"') {
                        trim3 = et2.m(1, 1, trim3);
                    }
                    vl6Var.b.put(trim2, trim3);
                }
            }
        }
        hashMap.put(str.trim().toLowerCase(), vl6Var);
    }

    public final void A(int i, String str, HashMap hashMap) {
        String trim = str.trim();
        if (TextUtils.isEmpty(trim)) {
            return;
        }
        if (trim.charAt(0) == '(') {
            Matcher matcher = z3d.A0.matcher(trim);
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
                throw new Exception(m00.i("Premature end of parens in ", trim));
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
                                    c(matcher6.group(3), matcher6.group(2).split(","));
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
                                    o(matcher8.group(1));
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
                                    throw new Exception(of4.r("Premature left-side return of ", str5, " in ", trim));
                                }
                                B(matcher9.group(2), hashMap, zArr, i5);
                                if (zArr[0]) {
                                    throw new Exception(of4.r("Premature right-side return of ", str5, " in ", trim));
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
        Matcher matcher = z3d.y0.matcher(trim);
        if (matcher.find()) {
            trim = trim.substring(matcher.group(0).length());
        } else {
            Matcher matcher2 = z3d.z0.matcher(trim);
            if (matcher2.find()) {
                trim = trim.substring(matcher2.group(0).length());
                zArr[0] = true;
            }
        }
        A(i, trim, hashMap);
    }

    public final boolean C() {
        ov1 ov1Var = ((zsc) this.e).b.a.E3;
        if (ov1Var == null) {
            return false;
        }
        if (ov1Var.i9 != null) {
            return true;
        }
        Dialog visibleDialog = ov1Var.getVisibleDialog();
        return visibleDialog != null && visibleDialog.isShowing();
    }

    public final boolean D() {
        return ((ArrayList) this.d).isEmpty();
    }

    public final void G(float f2) {
        ChatActivityEnterView chatActivityEnterView = ((zsc) this.e).b.a;
        if (Math.abs(chatActivityEnterView.d6 - f2) >= 0.002f) {
            chatActivityEnterView.d6 = f2;
            if (chatActivityEnterView.D2 == null || Float.isNaN(f2)) {
                return;
            }
            chatActivityEnterView.D2.setAlpha(chatActivityEnterView.f6 * chatActivityEnterView.d6);
        }
    }

    public final void H(float f2, float f3) {
        rsc rscVar;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        zsc zscVar = (zsc) this.e;
        c cVar = zscVar.b;
        rsc rscVar2 = zscVar.L;
        boolean z = (rscVar2 == null || rscVar2.R) ? false : true;
        if (Float.isNaN(f2) || (rscVar = zscVar.L) == null || (zscVar.c == 0 && !z)) {
            cVar.g(Float.NaN, 0.0f);
            return;
        }
        rscVar.getLocationInWindow(iArr2);
        ((ViewGroup) this.d).getLocationInWindow(iArr);
        cVar.g((f2 + iArr2[1]) - iArr[1], f3);
    }

    public final void I() {
        zsc zscVar = (zsc) this.e;
        String trim = zscVar.n.trim();
        if (trim.isEmpty()) {
            return;
        }
        Log.d("VoiceLive", "field: send " + trim.length() + " chars as text");
        zscVar.n("field send");
        ChatActivityEnterView chatActivityEnterView = zscVar.b.a;
        int i = ChatActivityEnterView.X7;
        chatActivityEnterView.M2(trim, new bw1(chatActivityEnterView, (byte) 21));
    }

    public final void J(float f2, float f3, float f4, float f5) {
        zsc zscVar = (zsc) this.e;
        int[] iArr = zscVar.f0;
        int[] iArr2 = zscVar.e0;
        l7 l7Var = zscVar.Y;
        if (l7Var == null || zscVar.L == null) {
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
        zscVar.L.getLocationInWindow(iArr2);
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
                            sb = of4.s(trim3);
                            str = trim2;
                        } else {
                            b(trim2, trim3, hashMap);
                        }
                    }
                } else {
                    sb.append(trim);
                    if (!trim.endsWith(";")) {
                        break;
                    }
                }
            }
            b(str, sb.toString(), hashMap);
        }
        if (str != null && sb != null) {
            b(str, sb.toString(), hashMap);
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
        if (((c4d) this.c) == null) {
            c4d c4dVar = (c4d) ((ArrayDeque) this.b).pollFirst();
            this.c = c4dVar;
            if (c4dVar != null) {
                ?? r2 = 0;
                r2 = 0;
                r2 = 0;
                r2 = 0;
                a4d a4dVar = new a4d(this, c4dVar, r2);
                this.d = a4dVar;
                gl.e3(a4dVar, 10000L);
                b29 b29Var = c4dVar.b;
                String str = b29Var.b;
                String str2 = b29Var.f;
                b4d b4dVar = new b4d(this, c4dVar);
                gs9 k = h4d.k(str);
                byte[] f2 = h4d.f(str2);
                if (k != null && f2 != null) {
                    byte b = 1;
                    try {
                        z = t4d.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        ae4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (h4d.y) {
                            h4d h4dVar = h4d.A;
                            if (h4dVar != null) {
                                h4dVar.q();
                                h4d.A = null;
                            }
                            try {
                                h4d h4dVar2 = new h4d(k, str2, f2);
                                h4d.A = h4dVar2;
                                h4dVar2.x = b4dVar;
                                tr trVar = tr.f;
                                if (trVar != null) {
                                    trVar.d.add(h4dVar2);
                                }
                                h4dVar2.j.execute(new e4d(h4dVar2, b));
                                gl.d3(new e4d(h4dVar2, (byte) 2));
                                r2 = h4d.A.i.getLocalPort();
                            } catch (Exception e) {
                                ae4.g(e, true);
                                h4d h4dVar3 = h4d.A;
                                if (h4dVar3 != null) {
                                    h4dVar3.q();
                                    h4d.A = null;
                                }
                            }
                        }
                    }
                }
                c4dVar.d = r2;
                if (r2 == 0) {
                    p(c4dVar);
                }
            }
        }
    }

    public final void a(pr7 pr7Var) {
        ((ArrayList) this.b).add(pr7Var);
    }

    public final void c(String str, String[] strArr) {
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

    public final Object clone() {
        switch (this.a) {
            case 10:
                d4d d4dVar = new d4d((byte) 10);
                d4dVar.b = new ArrayList((ArrayList) this.b);
                d4dVar.c = new ArrayList((ArrayList) this.c);
                d4dVar.d = (String) this.d;
                d4dVar.e = (String) this.e;
                return d4dVar;
            default:
                return super.clone();
        }
    }

    public final ul0 d(rsc rscVar) {
        ul0 ul0Var;
        ml0 ml0Var;
        ChatActivityEnterView chatActivityEnterView = ((zsc) this.e).b.a;
        int i = ChatActivityEnterView.X7;
        bb2 G0 = chatActivityEnterView.G0();
        wl0 wl0Var = chatActivityEnterView.K1;
        if (wl0Var == null || G0 == null || (ul0Var = G0.r) == null || (ml0Var = ul0Var.w) == null) {
            return null;
        }
        return wl0Var.c(rscVar, ml0Var, false);
    }

    @Override // dg9
    public final void e() {
        gl.e3(new xf9((ov1) this.b, (Activity) this.c, (ysb) this.d, (a87) this.e, (byte) 2), 200L);
    }

    public final void f(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.d;
        canvas.clipRect(0, 0, i, gl.M(14.66f));
        RectF rectF = gl.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, gl.M(14.66f));
        canvas.saveLayerAlpha(rectF, nr7.d4, 31);
        if (ve6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int M = i - gl.M(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            ug3 ug3Var = (ug3) arrayList.get(i2);
            M = yo8.B(4.0f, ug3Var.g, M);
            if (M < 0) {
                break;
            }
            if (ve6.a0) {
                canvas.translate(-ug3Var.g, 0.0f);
                ug3Var.a(canvas);
                canvas.translate(-gl.M(4.0f), 0.0f);
            } else {
                ug3Var.a(canvas);
                canvas.translate(gl.M(4.0f) + ug3Var.g, 0.0f);
            }
            i2++;
        }
        if (i2 < arrayList.size()) {
            int size = arrayList.size() - i2;
            ug3 ug3Var2 = (ug3) this.e;
            if (ug3Var2 == null || ug3Var2.a != size) {
                tg3 tg3Var = (tg3) this.b;
                ug3 ug3Var3 = new ug3();
                ug3Var3.a = size;
                spb spbVar = new spb(mm9.j(size, "+"), 10.0f, gl.o());
                spbVar.q(tg3Var);
                ug3Var3.c = spbVar;
                int M2 = gl.M(9.32f);
                spb spbVar2 = ug3Var3.c;
                ug3Var3.g = M2 + ((int) spbVar2.c);
                spbVar2.h();
                int i3 = ctb.n8;
                ug3Var3.f = i3;
                ug3Var3.e = true;
                ug3Var3.d = ctb.w0(null, i3, false);
                this.e = ug3Var3;
                ug3Var2 = ug3Var3;
            }
            if (ve6.a0) {
                canvas.translate(-ug3Var2.g, 0.0f);
                ((ug3) this.e).a(canvas);
                canvas.translate(-gl.M(4.0f), 0.0f);
            } else {
                ug3Var2.a(canvas);
                canvas.translate(gl.M(4.0f) + ((ug3) this.e).g, 0.0f);
            }
        }
        canvas.restore();
    }

    @Override // m19
    public final Object get() {
        switch (this.a) {
            case 5:
                return new fl4((ik4) ((fo3) this.b).b, (yfa) ((l19) this.c).get(), (qy2) ((fo3) this.d).b, (wfa) ((l19) this.e).get());
            default:
                return new rda((Executor) ((m19) this.b).get(), (ww9) ((m19) this.c).get(), (vn3) ((gs9) this.d).get(), (ww9) ((m19) this.e).get());
        }
    }

    @Override // dg9
    public final void h() {
        gl.e3(new tm1((ov1) this.b, (a87) this.e, (byte) 8), 200L);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f2  */
    @Override // x89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(View view, m99 m99Var, boolean z, boolean z2) {
        float f2;
        float f3;
        n99 n99Var;
        k99 k;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        n99 n99Var2;
        k99 k2;
        float f8;
        int i2;
        float f9;
        float f10 = 0.0f;
        switch (this.a) {
            case 12:
                ov1 ov1Var = (ov1) this.b;
                tf0 K6 = ov1Var.K6(((a87) this.c).e1(), true);
                if (K6 instanceof yc2) {
                    n99 n99Var3 = ((yc2) K6).O;
                    k99 k3 = n99Var3.k(m99Var);
                    if (k3 == null) {
                        f5 = 0.0f;
                        f2 = f10;
                        f3 = f5;
                        ov1Var.vb(K6, (a87) this.c, (y89) this.d, view, f2, f3, m99Var, false, (m99Var == null && m99Var.a) ? true : z, z2, false);
                        ((zm8) this.e).b(false);
                        break;
                    } else {
                        f10 = n99Var3.b + k3.w + (k3.z / 2.0f);
                        f4 = n99Var3.c + k3.x;
                        i = k3.A;
                    }
                } else if (!(K6 instanceof rl1) || (k = (n99Var = ((rl1) K6).F0).k(m99Var)) == null) {
                    f2 = 0.0f;
                    f3 = 0.0f;
                    ov1Var.vb(K6, (a87) this.c, (y89) this.d, view, f2, f3, m99Var, false, (m99Var == null && m99Var.a) ? true : z, z2, false);
                    ((zm8) this.e).b(false);
                } else {
                    f10 = n99Var.b + k.w + (k.z / 2.0f);
                    f4 = n99Var.c + k.x;
                    i = k.A;
                }
                f5 = (i / 2.0f) + f4;
                f2 = f10;
                f3 = f5;
                ov1Var.vb(K6, (a87) this.c, (y89) this.d, view, f2, f3, m99Var, false, (m99Var == null && m99Var.a) ? true : z, z2, false);
                ((zm8) this.e).b(false);
                break;
            default:
                ov1 ov1Var2 = (ov1) this.b;
                tf0 K62 = ov1Var2.K6(((a87) this.c).e1(), true);
                if (K62 instanceof yc2) {
                    n99 n99Var4 = ((yc2) K62).O;
                    k99 k4 = n99Var4.k(m99Var);
                    if (k4 == null) {
                        f9 = 0.0f;
                        f6 = f10;
                        f7 = f9;
                        ov1Var2.vb(K62, (a87) this.c, (y89) this.d, view, f6, f7, m99Var, false, (m99Var == null && m99Var.a) ? true : z, z2, false);
                        ((oyb) this.e).b(false);
                        break;
                    } else {
                        f10 = n99Var4.b + k4.w + (k4.z / 2.0f);
                        f8 = n99Var4.c + k4.x;
                        i2 = k4.A;
                    }
                } else if (!(K62 instanceof rl1) || (k2 = (n99Var2 = ((rl1) K62).F0).k(m99Var)) == null) {
                    f6 = 0.0f;
                    f7 = 0.0f;
                    ov1Var2.vb(K62, (a87) this.c, (y89) this.d, view, f6, f7, m99Var, false, (m99Var == null && m99Var.a) ? true : z, z2, false);
                    ((oyb) this.e).b(false);
                } else {
                    f10 = n99Var2.b + k2.w + (k2.z / 2.0f);
                    f8 = n99Var2.c + k2.x;
                    i2 = k2.A;
                }
                f9 = (i2 / 2.0f) + f8;
                f6 = f10;
                f7 = f9;
                ov1Var2.vb(K62, (a87) this.c, (y89) this.d, view, f6, f7, m99Var, false, (m99Var == null && m99Var.a) ? true : z, z2, false);
                ((oyb) this.e).b(false);
                break;
        }
    }

    @Override // x89
    public final boolean k() {
        byte b = this.a;
        return true;
    }

    @Override // x89
    public final boolean l() {
        byte b = this.a;
        return false;
    }

    @Override // dg9
    public final void m() {
        ov1 ov1Var = (ov1) this.b;
        ov1Var.showDialog(new np8((e) ov1Var, 3, true));
    }

    public final void n(as7 as7Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.b).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.b).size());
            ArrayList arrayList2 = (ArrayList) this.b;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                pr7 pr7Var = (pr7) obj;
                IconCompat a = pr7Var.a();
                boolean z = pr7Var.d;
                Bundle bundle2 = pr7Var.a;
                Notification.Action.Builder a2 = ls7.a(a != null ? kve.a(a, null) : null, pr7Var.h, pr7Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    ms7.a(a2, z);
                }
                if (i2 >= 31) {
                    ns7.a(a2, false);
                }
                ks7.a(a2, bundle3);
                me9[] me9VarArr = pr7Var.c;
                if (me9VarArr != null) {
                    for (RemoteInput remoteInput : me9.a(me9VarArr)) {
                        ks7.b(a2, remoteInput);
                    }
                }
                arrayList.add(ks7.c(a2));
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
        Bundle bundle4 = as7Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            as7Var.v = bundle4;
        }
        bundle4.putBundle("android.wearable.EXTENSIONS", bundle);
    }

    public final String o(String str) {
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
                c(matcher.group(2), matcher.group(1).split(","));
            }
        } catch (Exception e) {
            arrayList.clear();
            ae4.g(e, true);
        }
        return TextUtils.join("", arrayList);
    }

    public final void p(c4d c4dVar) {
        if (((c4d) this.c) != c4dVar) {
            return;
        }
        a4d a4dVar = (a4d) this.d;
        if (a4dVar != null) {
            gl.r(a4dVar);
            this.d = null;
        }
        a4d a4dVar2 = (a4d) this.e;
        if (a4dVar2 != null) {
            gl.r(a4dVar2);
            this.e = null;
        }
        synchronized (h4d.y) {
            h4d h4dVar = h4d.A;
            if (h4dVar != null) {
                h4dVar.q();
                h4d.A = null;
            }
        }
        this.c = null;
        c4dVar.c.run(-1L);
        L();
    }

    @Override // x89
    public final void q(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
        byte b = this.a;
    }

    @Override // x89
    public final void r() {
        byte b = this.a;
    }

    public final float s() {
        l7 l7Var = ((zsc) this.e).Y;
        if (l7Var == null) {
            return -1.0f;
        }
        if (l7Var.getLayout() != null) {
            return l7Var.getLayout().getHeight();
        }
        return 0.0f;
    }

    @Override // x89
    public final boolean t() {
        byte b = this.a;
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                return ((mi4) this.e).toString();
            default:
                return super.toString();
        }
    }

    public final vw3 u() {
        ChatActivityEnterView chatActivityEnterView = ((zsc) this.e).b.a;
        long j = chatActivityEnterView.o7;
        if (j == 0) {
            return null;
        }
        if (chatActivityEnterView.Q6 != j) {
            chatActivityEnterView.Q6 = j;
            TLRPC.TL_availableEffect Z0 = fg7.s1(chatActivityEnterView.R).Z0(chatActivityEnterView.o7);
            chatActivityEnterView.R6 = Z0 != null ? zw3.g(Z0.emoticon) : null;
        }
        return chatActivityEnterView.R6;
    }

    public final boolean v(RectF rectF, boolean z) {
        char c;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        zsc zscVar = (zsc) this.e;
        if (zscVar.L != null) {
            ChatActivityEnterView chatActivityEnterView = zscVar.b.a;
            vra vraVar = chatActivityEnterView.b2;
            RectF rectF2 = chatActivityEnterView.G4;
            if (vraVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr3);
                vraVar.getLocationInWindow(iArr4);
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
                zscVar.L.getLocationInWindow(iArr2);
                ((ViewGroup) this.d).getLocationInWindow(iArr);
                rectF.offset(iArr[c] - iArr2[c], iArr[1] - iArr2[1]);
                return true;
            }
        }
        return false;
    }

    public final float w() {
        ov1 ov1Var = ((zsc) this.e).b.a.E3;
        if (ov1Var == null) {
            return 0.0f;
        }
        if (ov1Var.T8 != null) {
            return ov1Var.d9 * 0.2f;
        }
        return ov1Var.Z8 * (ov1Var.b9 != null ? ov1Var.c9 : 1.0f);
    }

    public final float x() {
        iy1 iy1Var = ((zsc) this.e).b.a.F0;
        return iy1Var != null ? iy1Var.getTextSize() : gl.M(18.0f);
    }

    public final boolean y() {
        ov1 ov1Var = ((zsc) this.e).b.a.E3;
        return ov1Var == null || !ov1Var.y();
    }

    public final boolean z() {
        return DictationAsr.G() && DictationAsr.I().length > 0;
    }

    private final void E() {
    }

    private final void F() {
    }

    public /* synthetic */ d4d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ d4d(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public d4d(yy2 yy2Var, r93 r93Var, wi1 wi1Var) {
        this.a = (byte) 14;
        this.b = yy2Var;
        this.c = wi1Var;
        this.d = m1e.a(ConnectionsManager.DEFAULT_DATACENTER_ID, null, 6);
        this.e = new red((byte) 7);
        hy5 hy5Var = (hy5) yy2Var.c().get(qi5.c);
        if (hy5Var != null) {
            hy5Var.invokeOnCompletion(new om7(r93Var, this, (byte) 1));
        }
    }

    public /* synthetic */ d4d(byte b, boolean z) {
        this.a = b;
    }

    public d4d(tg3 tg3Var) {
        this.a = (byte) 4;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = null;
        this.b = tg3Var;
    }

    public d4d(byte b) {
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

    public d4d(Context context) {
        this.a = (byte) 2;
        this.b = context != null ? context.getApplicationContext() : null;
        this.d = dk7.b;
        if (context == null) {
            this.e = d00.f;
        }
    }

    public d4d(n83 n83Var, t83 t83Var, q28 q28Var) {
        this.a = (byte) 11;
        this.b = n83Var;
        this.c = t83Var;
        this.d = q28Var;
    }

    public d4d(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = new SparseBooleanArray();
        this.c = new os(0);
        int size = arrayList.size();
        int i = TLObject.FLAG_31;
        d28 d28Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            d28 d28Var2 = (d28) arrayList.get(i2);
            int i3 = d28Var2.e;
            if (i3 > i) {
                d28Var = d28Var2;
                i = i3;
            }
        }
        this.e = d28Var;
    }

    public d4d(String str) {
        this.a = (byte) 18;
        this.b = new ArrayList();
        this.d = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
        this.e = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
        this.c = str;
    }

    public d4d(ce9 ce9Var, nn7 nn7Var, ap4 ap4Var, nn7 nn7Var2) {
        Object obj;
        this.a = (byte) 9;
        if (ce9Var != null) {
            obj = pr5.q(ce9Var);
        } else {
            nr5 nr5Var = pr5.b;
            obj = ce9.e;
        }
        this.b = obj;
        this.c = nn7Var;
        this.d = ap4Var;
        this.e = nn7Var2;
    }

    public d4d(zsc zscVar, ViewGroup viewGroup) {
        this.a = (byte) 17;
        this.e = zscVar;
        this.d = viewGroup;
        this.b = new int[2];
        this.c = new int[2];
    }

    private final void g(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    private final void i(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
