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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class d5d implements d29, q99, ug9, e29 {
    public static volatile d5d f;
    public static final s28 h = new s28();
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public d5d(File file) {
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
        pm6 pm6Var = (pm6) hashMap.get("content-type");
        String str = pm6Var == null ? null : (String) pm6Var.b.get("boundary");
        if (str != null) {
            int length = str.length() + 2;
            om6 om6Var = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                if (readLine.length() == length && readLine.substring(2).equals(str)) {
                    if (om6Var != null) {
                        om6Var.d = (jArr[0] - length) - 2;
                        arrayList.add(om6Var);
                        pm6 pm6Var2 = (pm6) om6Var.a.get("content-location");
                        hashMap2.put(pm6Var2 == null ? null : pm6Var2.a, om6Var);
                    }
                    om6Var = new om6();
                    om6Var.b = (File) this.b;
                    om6Var.a.putAll(K(bufferedReader));
                    om6Var.c = jArr[0];
                }
            }
            if (om6Var != null && om6Var.c != 0 && om6Var.d != 0) {
                arrayList.add(om6Var);
                pm6 pm6Var3 = (pm6) om6Var.a.get("content-location");
                hashMap2.put(pm6Var3 != null ? pm6Var3.a : null, om6Var);
            }
        }
        bufferedReader.close();
    }

    public static void b(String str, String str2, HashMap hashMap) {
        pm6 pm6Var = new pm6();
        String[] split = str2.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                int indexOf = trim.indexOf(61);
                if (i == 0 || indexOf < 0) {
                    pm6Var.a = trim;
                } else {
                    String trim2 = trim.substring(0, indexOf).trim();
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (trim3.length() >= 2 && trim3.charAt(0) == '\"' && trim3.charAt(trim3.length() - 1) == '\"') {
                        trim3 = wt2.n(1, 1, trim3);
                    }
                    pm6Var.b.put(trim2, trim3);
                }
            }
        }
        hashMap.put(str.trim().toLowerCase(), pm6Var);
    }

    public final void A(int i, String str, HashMap hashMap) {
        String trim = str.trim();
        if (TextUtils.isEmpty(trim)) {
            return;
        }
        if (trim.charAt(0) == '(') {
            Matcher matcher = z4d.A0.matcher(trim);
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
                throw new Exception(z00.i("Premature end of parens in ", trim));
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
                                    throw new Exception(jg4.q("Premature left-side return of ", str5, " in ", trim));
                                }
                                B(matcher9.group(2), hashMap, zArr, i5);
                                if (zArr[0]) {
                                    throw new Exception(jg4.q("Premature right-side return of ", str5, " in ", trim));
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
        Matcher matcher = z4d.y0.matcher(trim);
        if (matcher.find()) {
            trim = trim.substring(matcher.group(0).length());
        } else {
            Matcher matcher2 = z4d.z0.matcher(trim);
            if (matcher2.find()) {
                trim = trim.substring(matcher2.group(0).length());
                zArr[0] = true;
            }
        }
        A(i, trim, hashMap);
    }

    public final boolean C() {
        bw1 bw1Var = ((wtc) this.e).b.a.E3;
        if (bw1Var == null) {
            return false;
        }
        if (bw1Var.i9 != null) {
            return true;
        }
        Dialog visibleDialog = bw1Var.getVisibleDialog();
        return visibleDialog != null && visibleDialog.isShowing();
    }

    public final boolean D() {
        return ((ArrayList) this.d).isEmpty();
    }

    public final void G(float f2) {
        ChatActivityEnterView chatActivityEnterView = ((wtc) this.e).b.a;
        if (Math.abs(chatActivityEnterView.e6 - f2) >= 0.002f) {
            chatActivityEnterView.e6 = f2;
            if (chatActivityEnterView.D2 == null || Float.isNaN(f2)) {
                return;
            }
            chatActivityEnterView.D2.setAlpha(chatActivityEnterView.g6 * chatActivityEnterView.e6);
        }
    }

    public final void H(float f2, float f3) {
        otc otcVar;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        wtc wtcVar = (wtc) this.e;
        c cVar = wtcVar.b;
        otc otcVar2 = wtcVar.L;
        boolean z = (otcVar2 == null || otcVar2.R) ? false : true;
        if (Float.isNaN(f2) || (otcVar = wtcVar.L) == null || (wtcVar.c == 0 && !z)) {
            cVar.g(Float.NaN, 0.0f);
            return;
        }
        otcVar.getLocationInWindow(iArr2);
        ((ViewGroup) this.d).getLocationInWindow(iArr);
        cVar.g((f2 + iArr2[1]) - iArr[1], f3);
    }

    public final void I() {
        wtc wtcVar = (wtc) this.e;
        String trim = wtcVar.n.trim();
        if (trim.isEmpty()) {
            return;
        }
        ve4.b("VoiceLive: field: send " + trim.length() + " chars as text");
        wtcVar.k("field send", true);
        ChatActivityEnterView chatActivityEnterView = wtcVar.b.a;
        int i = ChatActivityEnterView.Y7;
        chatActivityEnterView.M2(trim, new ow1(chatActivityEnterView, (byte) 21));
    }

    public final void J(float f2, float f3, float f4, float f5) {
        wtc wtcVar = (wtc) this.e;
        int[] iArr = wtcVar.f0;
        int[] iArr2 = wtcVar.e0;
        l7 l7Var = wtcVar.Y;
        if (l7Var == null || wtcVar.L == null) {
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
        wtcVar.L.getLocationInWindow(iArr2);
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
                            sb = jg4.r(trim3);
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
        if (((c5d) this.c) == null) {
            c5d c5dVar = (c5d) ((ArrayDeque) this.b).pollFirst();
            this.c = c5dVar;
            if (c5dVar != null) {
                ?? r2 = 0;
                r2 = 0;
                r2 = 0;
                r2 = 0;
                a5d a5dVar = new a5d(this, c5dVar, r2);
                this.d = a5dVar;
                ol.e3(a5dVar, 10000L);
                t29 t29Var = c5dVar.b;
                String str = t29Var.b;
                String str2 = t29Var.f;
                b5d b5dVar = new b5d(this, c5dVar);
                ys9 k = h5d.k(str);
                byte[] f2 = h5d.f(str2);
                if (k != null && f2 != null) {
                    byte b = 1;
                    try {
                        z = t5d.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        ve4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (h5d.y) {
                            h5d h5dVar = h5d.A;
                            if (h5dVar != null) {
                                h5dVar.q();
                                h5d.A = null;
                            }
                            try {
                                h5d h5dVar2 = new h5d(k, str2, f2);
                                h5d.A = h5dVar2;
                                h5dVar2.x = b5dVar;
                                gs gsVar = gs.f;
                                if (gsVar != null) {
                                    gsVar.d.add(h5dVar2);
                                }
                                h5dVar2.j.execute(new e5d(h5dVar2, b));
                                ol.d3(new e5d(h5dVar2, (byte) 2));
                                r2 = h5d.A.i.getLocalPort();
                            } catch (Exception e) {
                                ve4.g(e, true);
                                h5d h5dVar3 = h5d.A;
                                if (h5dVar3 != null) {
                                    h5dVar3.q();
                                    h5d.A = null;
                                }
                            }
                        }
                    }
                }
                c5dVar.d = r2;
                if (r2 == 0) {
                    q(c5dVar);
                }
            }
        }
    }

    public final void a(gs7 gs7Var) {
        ((ArrayList) this.b).add(gs7Var);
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
                d5d d5dVar = new d5d((byte) 10);
                d5dVar.b = new ArrayList((ArrayList) this.b);
                d5dVar.c = new ArrayList((ArrayList) this.c);
                d5dVar.d = (String) this.d;
                d5dVar.e = (String) this.e;
                return d5dVar;
            default:
                return super.clone();
        }
    }

    public final gm0 d(otc otcVar) {
        gm0 gm0Var;
        yl0 yl0Var;
        ChatActivityEnterView chatActivityEnterView = ((wtc) this.e).b.a;
        int i = ChatActivityEnterView.Y7;
        ob2 G0 = chatActivityEnterView.G0();
        im0 im0Var = chatActivityEnterView.K1;
        if (im0Var == null || G0 == null || (gm0Var = G0.r) == null || (yl0Var = gm0Var.w) == null) {
            return null;
        }
        return im0Var.c(otcVar, yl0Var, false);
    }

    @Override // ug9
    public final void e() {
        ol.e3(new og9((bw1) this.b, (Activity) this.c, (stb) this.d, (t87) this.e, (byte) 2), 200L);
    }

    public final void f(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.d;
        canvas.clipRect(0, 0, i, ol.M(14.66f));
        RectF rectF = ol.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, ol.M(14.66f));
        canvas.saveLayerAlpha(rectF, es7.d4, 31);
        if (pf6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int M = i - ol.M(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            nh3 nh3Var = (nh3) arrayList.get(i2);
            M = op8.B(4.0f, nh3Var.g, M);
            if (M < 0) {
                break;
            }
            if (pf6.a0) {
                canvas.translate(-nh3Var.g, 0.0f);
                nh3Var.a(canvas);
                canvas.translate(-ol.M(4.0f), 0.0f);
            } else {
                nh3Var.a(canvas);
                canvas.translate(ol.M(4.0f) + nh3Var.g, 0.0f);
            }
            i2++;
        }
        if (i2 < arrayList.size()) {
            int size = arrayList.size() - i2;
            nh3 nh3Var2 = (nh3) this.e;
            if (nh3Var2 == null || nh3Var2.a != size) {
                mh3 mh3Var = (mh3) this.b;
                nh3 nh3Var3 = new nh3();
                nh3Var3.a = size;
                nqb nqbVar = new nqb(dn9.k(size, "+"), 10.0f, ol.o());
                nqbVar.q(mh3Var);
                nh3Var3.c = nqbVar;
                int M2 = ol.M(9.32f);
                nqb nqbVar2 = nh3Var3.c;
                nh3Var3.g = M2 + ((int) nqbVar2.c);
                nqbVar2.h();
                int i3 = xtb.n8;
                nh3Var3.f = i3;
                nh3Var3.e = true;
                nh3Var3.d = xtb.w0(null, i3, false);
                this.e = nh3Var3;
                nh3Var2 = nh3Var3;
            }
            if (pf6.a0) {
                canvas.translate(-nh3Var2.g, 0.0f);
                ((nh3) this.e).a(canvas);
                canvas.translate(-ol.M(4.0f), 0.0f);
            } else {
                nh3Var2.a(canvas);
                canvas.translate(ol.M(4.0f) + ((nh3) this.e).g, 0.0f);
            }
        }
        canvas.restore();
    }

    @Override // ug9
    public final void g() {
        ol.e3(new gn1((bw1) this.b, (t87) this.e, (byte) 8), 200L);
    }

    @Override // e29
    public final Object get() {
        switch (this.a) {
            case 5:
                return new am4((cl4) ((ju5) this.b).a, (oga) ((d29) this.c).get(), (jz2) ((ju5) this.d).a, (mga) ((d29) this.e).get());
            default:
                return new hea((Executor) ((e29) this.b).get(), (nx9) ((e29) this.c).get(), (no3) ((ys9) this.d).get(), (nx9) ((e29) this.e).get());
        }
    }

    @Override // ug9
    public final void j() {
        bw1 bw1Var = (bw1) this.b;
        bw1Var.showDialog(new dq8((e) bw1Var, 3, true));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f2  */
    @Override // q99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(View view, fa9 fa9Var, boolean z, boolean z2) {
        float f2;
        float f3;
        ga9 ga9Var;
        da9 k;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        ga9 ga9Var2;
        da9 k2;
        float f8;
        int i2;
        float f9;
        float f10 = 0.0f;
        switch (this.a) {
            case 12:
                bw1 bw1Var = (bw1) this.b;
                gg0 L6 = bw1Var.L6(((t87) this.c).e1(), true);
                if (L6 instanceof ld2) {
                    ga9 ga9Var3 = ((ld2) L6).O;
                    da9 k3 = ga9Var3.k(fa9Var);
                    if (k3 == null) {
                        f5 = 0.0f;
                        f2 = f10;
                        f3 = f5;
                        bw1Var.wb(L6, (t87) this.c, (r99) this.d, view, f2, f3, fa9Var, false, (fa9Var == null && fa9Var.a) ? true : z, z2, false);
                        ((pn8) this.e).b(false);
                        break;
                    } else {
                        f10 = ga9Var3.b + k3.w + (k3.z / 2.0f);
                        f4 = ga9Var3.c + k3.x;
                        i = k3.A;
                    }
                } else if (!(L6 instanceof em1) || (k = (ga9Var = ((em1) L6).F0).k(fa9Var)) == null) {
                    f2 = 0.0f;
                    f3 = 0.0f;
                    bw1Var.wb(L6, (t87) this.c, (r99) this.d, view, f2, f3, fa9Var, false, (fa9Var == null && fa9Var.a) ? true : z, z2, false);
                    ((pn8) this.e).b(false);
                } else {
                    f10 = ga9Var.b + k.w + (k.z / 2.0f);
                    f4 = ga9Var.c + k.x;
                    i = k.A;
                }
                f5 = (i / 2.0f) + f4;
                f2 = f10;
                f3 = f5;
                bw1Var.wb(L6, (t87) this.c, (r99) this.d, view, f2, f3, fa9Var, false, (fa9Var == null && fa9Var.a) ? true : z, z2, false);
                ((pn8) this.e).b(false);
                break;
            default:
                bw1 bw1Var2 = (bw1) this.b;
                gg0 L62 = bw1Var2.L6(((t87) this.c).e1(), true);
                if (L62 instanceof ld2) {
                    ga9 ga9Var4 = ((ld2) L62).O;
                    da9 k4 = ga9Var4.k(fa9Var);
                    if (k4 == null) {
                        f9 = 0.0f;
                        f6 = f10;
                        f7 = f9;
                        bw1Var2.wb(L62, (t87) this.c, (r99) this.d, view, f6, f7, fa9Var, false, (fa9Var == null && fa9Var.a) ? true : z, z2, false);
                        ((jzb) this.e).b(false);
                        break;
                    } else {
                        f10 = ga9Var4.b + k4.w + (k4.z / 2.0f);
                        f8 = ga9Var4.c + k4.x;
                        i2 = k4.A;
                    }
                } else if (!(L62 instanceof em1) || (k2 = (ga9Var2 = ((em1) L62).F0).k(fa9Var)) == null) {
                    f6 = 0.0f;
                    f7 = 0.0f;
                    bw1Var2.wb(L62, (t87) this.c, (r99) this.d, view, f6, f7, fa9Var, false, (fa9Var == null && fa9Var.a) ? true : z, z2, false);
                    ((jzb) this.e).b(false);
                } else {
                    f10 = ga9Var2.b + k2.w + (k2.z / 2.0f);
                    f8 = ga9Var2.c + k2.x;
                    i2 = k2.A;
                }
                f9 = (i2 / 2.0f) + f8;
                f6 = f10;
                f7 = f9;
                bw1Var2.wb(L62, (t87) this.c, (r99) this.d, view, f6, f7, fa9Var, false, (fa9Var == null && fa9Var.a) ? true : z, z2, false);
                ((jzb) this.e).b(false);
                break;
        }
    }

    @Override // q99
    public final boolean l() {
        byte b = this.a;
        return true;
    }

    @Override // q99
    public final boolean m() {
        byte b = this.a;
        return false;
    }

    public final void n(rs7 rs7Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.b).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.b).size());
            ArrayList arrayList2 = (ArrayList) this.b;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                gs7 gs7Var = (gs7) obj;
                IconCompat a = gs7Var.a();
                boolean z = gs7Var.d;
                Bundle bundle2 = gs7Var.a;
                Notification.Action.Builder a2 = ct7.a(a != null ? jwe.a(a, null) : null, gs7Var.h, gs7Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    dt7.a(a2, z);
                }
                if (i2 >= 31) {
                    et7.a(a2, false);
                }
                bt7.a(a2, bundle3);
                df9[] df9VarArr = gs7Var.c;
                if (df9VarArr != null) {
                    for (RemoteInput remoteInput : df9.a(df9VarArr)) {
                        bt7.b(a2, remoteInput);
                    }
                }
                arrayList.add(bt7.c(a2));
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
        Bundle bundle4 = rs7Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            rs7Var.v = bundle4;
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
            ve4.g(e, true);
        }
        return TextUtils.join("", arrayList);
    }

    @Override // q99
    public final void p(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
        byte b = this.a;
    }

    public final void q(c5d c5dVar) {
        if (((c5d) this.c) != c5dVar) {
            return;
        }
        a5d a5dVar = (a5d) this.d;
        if (a5dVar != null) {
            ol.r(a5dVar);
            this.d = null;
        }
        a5d a5dVar2 = (a5d) this.e;
        if (a5dVar2 != null) {
            ol.r(a5dVar2);
            this.e = null;
        }
        synchronized (h5d.y) {
            h5d h5dVar = h5d.A;
            if (h5dVar != null) {
                h5dVar.q();
                h5d.A = null;
            }
        }
        this.c = null;
        c5dVar.c.run(-1L);
        L();
    }

    @Override // q99
    public final void r() {
        byte b = this.a;
    }

    public final float s() {
        l7 l7Var = ((wtc) this.e).Y;
        if (l7Var == null) {
            return -1.0f;
        }
        if (l7Var.getLayout() != null) {
            return l7Var.getLayout().getHeight();
        }
        return 0.0f;
    }

    public final ox3 t() {
        ChatActivityEnterView chatActivityEnterView = ((wtc) this.e).b.a;
        long j = chatActivityEnterView.p7;
        if (j == 0) {
            return null;
        }
        if (chatActivityEnterView.R6 != j) {
            chatActivityEnterView.R6 = j;
            TLRPC.TL_availableEffect Z0 = zg7.s1(chatActivityEnterView.R).Z0(chatActivityEnterView.p7);
            chatActivityEnterView.S6 = Z0 != null ? sx3.g(Z0.emoticon) : null;
        }
        return chatActivityEnterView.S6;
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                return ((gj4) this.e).toString();
            default:
                return super.toString();
        }
    }

    @Override // q99
    public final boolean u() {
        byte b = this.a;
        return false;
    }

    public final boolean v(RectF rectF, boolean z) {
        char c;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        wtc wtcVar = (wtc) this.e;
        if (wtcVar.L != null) {
            ChatActivityEnterView chatActivityEnterView = wtcVar.b.a;
            psa psaVar = chatActivityEnterView.b2;
            RectF rectF2 = chatActivityEnterView.G4;
            if (psaVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr3);
                psaVar.getLocationInWindow(iArr4);
                float f2 = iArr3[0] - iArr4[0];
                float f3 = iArr3[1] - iArr4[1];
                if (z) {
                    rectF.set(f2 + 0.0f, 0.0f, (f2 + chatActivityEnterView.getWidth()) - 0.0f, f3);
                    if (rectF.width() > ol.M(80.0f)) {
                        c = 0;
                    }
                } else {
                    c = 0;
                    float width = (chatActivityEnterView.getWidth() + f2) - ol.M(64.0f);
                    if (chatActivityEnterView.D2 != null && !rectF2.isEmpty() && chatActivityEnterView.D2.getVisibility() == 0) {
                        chatActivityEnterView.D2.getLocationInWindow(new int[2]);
                        width = ((r6[0] - iArr4[0]) + rectF2.left) - ol.M(8.0f);
                    }
                    rectF.set(f2, 0.0f, width, f3);
                    if (rectF.width() <= ol.M(80.0f)) {
                        return false;
                    }
                }
                wtcVar.L.getLocationInWindow(iArr2);
                ((ViewGroup) this.d).getLocationInWindow(iArr);
                rectF.offset(iArr[c] - iArr2[c], iArr[1] - iArr2[1]);
                return true;
            }
        }
        return false;
    }

    public final float w() {
        bw1 bw1Var = ((wtc) this.e).b.a.E3;
        if (bw1Var == null) {
            return 0.0f;
        }
        if (bw1Var.T8 != null) {
            return bw1Var.d9 * 0.2f;
        }
        return bw1Var.Z8 * (bw1Var.b9 != null ? bw1Var.c9 : 1.0f);
    }

    public final float x() {
        vy1 vy1Var = ((wtc) this.e).b.a.F0;
        return vy1Var != null ? vy1Var.getTextSize() : ol.M(18.0f);
    }

    public final boolean y() {
        bw1 bw1Var = ((wtc) this.e).b.a.E3;
        return bw1Var == null || !bw1Var.y();
    }

    public final boolean z() {
        return DictationAsr.J() && DictationAsr.L().length > 0;
    }

    private final void E() {
    }

    private final void F() {
    }

    public /* synthetic */ d5d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ d5d(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public d5d(rz2 rz2Var, ka3 ka3Var, jj1 jj1Var) {
        this.a = (byte) 14;
        this.b = rz2Var;
        this.c = jj1Var;
        this.d = n2e.a(ConnectionsManager.DEFAULT_DATACENTER_ID, null, 6);
        this.e = new sfd((byte) 7);
        bz5 bz5Var = (bz5) rz2Var.c().get(kj5.c);
        if (bz5Var != null) {
            bz5Var.invokeOnCompletion(new en7(ka3Var, this, (byte) 1));
        }
    }

    public /* synthetic */ d5d(byte b, boolean z) {
        this.a = b;
    }

    public d5d(mh3 mh3Var) {
        this.a = (byte) 4;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = null;
        this.b = mh3Var;
    }

    public d5d(byte b) {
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

    public d5d(Context context) {
        this.a = (byte) 2;
        this.b = context != null ? context.getApplicationContext() : null;
        this.d = xk7.b;
        if (context == null) {
            this.e = q00.f;
        }
    }

    public d5d(g93 g93Var, m93 m93Var, h38 h38Var) {
        this.a = (byte) 11;
        this.b = g93Var;
        this.c = m93Var;
        this.d = h38Var;
    }

    public d5d(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = new SparseBooleanArray();
        this.c = new bt(0);
        int size = arrayList.size();
        int i = TLObject.FLAG_31;
        u28 u28Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            u28 u28Var2 = (u28) arrayList.get(i2);
            int i3 = u28Var2.e;
            if (i3 > i) {
                u28Var = u28Var2;
                i = i3;
            }
        }
        this.e = u28Var;
    }

    public d5d(String str) {
        this.a = (byte) 18;
        this.b = new ArrayList();
        this.d = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
        this.e = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
        this.c = str;
    }

    public d5d(te9 te9Var, do7 do7Var, tp4 tp4Var, do7 do7Var2) {
        Object obj;
        this.a = (byte) 9;
        if (te9Var != null) {
            obj = js5.q(te9Var);
        } else {
            hs5 hs5Var = js5.b;
            obj = te9.e;
        }
        this.b = obj;
        this.c = do7Var;
        this.d = tp4Var;
        this.e = do7Var2;
    }

    public d5d(wtc wtcVar, ViewGroup viewGroup) {
        this.a = (byte) 17;
        this.e = wtcVar;
        this.d = viewGroup;
        this.b = new int[2];
        this.c = new int[2];
    }

    private final void h(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    private final void i(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
