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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class c5d implements c29, p99, tg9, d29 {
    public static volatile c5d f;
    public static final r28 h = new r28();
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public c5d(File file) {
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
        om6 om6Var = (om6) hashMap.get("content-type");
        String str = om6Var == null ? null : (String) om6Var.b.get("boundary");
        if (str != null) {
            int length = str.length() + 2;
            nm6 nm6Var = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                if (readLine.length() == length && readLine.substring(2).equals(str)) {
                    if (nm6Var != null) {
                        nm6Var.d = (jArr[0] - length) - 2;
                        arrayList.add(nm6Var);
                        om6 om6Var2 = (om6) nm6Var.a.get("content-location");
                        hashMap2.put(om6Var2 == null ? null : om6Var2.a, nm6Var);
                    }
                    nm6Var = new nm6();
                    nm6Var.b = (File) this.b;
                    nm6Var.a.putAll(K(bufferedReader));
                    nm6Var.c = jArr[0];
                }
            }
            if (nm6Var != null && nm6Var.c != 0 && nm6Var.d != 0) {
                arrayList.add(nm6Var);
                om6 om6Var3 = (om6) nm6Var.a.get("content-location");
                hashMap2.put(om6Var3 != null ? om6Var3.a : null, nm6Var);
            }
        }
        bufferedReader.close();
    }

    public static void b(String str, String str2, HashMap hashMap) {
        om6 om6Var = new om6();
        String[] split = str2.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                int indexOf = trim.indexOf(61);
                if (i == 0 || indexOf < 0) {
                    om6Var.a = trim;
                } else {
                    String trim2 = trim.substring(0, indexOf).trim();
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (trim3.length() >= 2 && trim3.charAt(0) == '\"' && trim3.charAt(trim3.length() - 1) == '\"') {
                        trim3 = wt2.n(1, 1, trim3);
                    }
                    om6Var.b.put(trim2, trim3);
                }
            }
        }
        hashMap.put(str.trim().toLowerCase(), om6Var);
    }

    public final void A(int i, String str, HashMap hashMap) {
        String trim = str.trim();
        if (TextUtils.isEmpty(trim)) {
            return;
        }
        if (trim.charAt(0) == '(') {
            Matcher matcher = y4d.A0.matcher(trim);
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
                                    throw new Exception(ig4.q("Premature left-side return of ", str5, " in ", trim));
                                }
                                B(matcher9.group(2), hashMap, zArr, i5);
                                if (zArr[0]) {
                                    throw new Exception(ig4.q("Premature right-side return of ", str5, " in ", trim));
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
        Matcher matcher = y4d.y0.matcher(trim);
        if (matcher.find()) {
            trim = trim.substring(matcher.group(0).length());
        } else {
            Matcher matcher2 = y4d.z0.matcher(trim);
            if (matcher2.find()) {
                trim = trim.substring(matcher2.group(0).length());
                zArr[0] = true;
            }
        }
        A(i, trim, hashMap);
    }

    public final boolean C() {
        bw1 bw1Var = ((vtc) this.e).b.a.E3;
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
        ChatActivityEnterView chatActivityEnterView = ((vtc) this.e).b.a;
        if (Math.abs(chatActivityEnterView.e6 - f2) >= 0.002f) {
            chatActivityEnterView.e6 = f2;
            if (chatActivityEnterView.D2 == null || Float.isNaN(f2)) {
                return;
            }
            chatActivityEnterView.D2.setAlpha(chatActivityEnterView.g6 * chatActivityEnterView.e6);
        }
    }

    public final void H(float f2, float f3) {
        ntc ntcVar;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        vtc vtcVar = (vtc) this.e;
        c cVar = vtcVar.b;
        ntc ntcVar2 = vtcVar.L;
        boolean z = (ntcVar2 == null || ntcVar2.R) ? false : true;
        if (Float.isNaN(f2) || (ntcVar = vtcVar.L) == null || (vtcVar.c == 0 && !z)) {
            cVar.g(Float.NaN, 0.0f);
            return;
        }
        ntcVar.getLocationInWindow(iArr2);
        ((ViewGroup) this.d).getLocationInWindow(iArr);
        cVar.g((f2 + iArr2[1]) - iArr[1], f3);
    }

    public final void I() {
        vtc vtcVar = (vtc) this.e;
        String trim = vtcVar.n.trim();
        if (trim.isEmpty()) {
            return;
        }
        ue4.b("VoiceLive: field: send " + trim.length() + " chars as text");
        vtcVar.k("field send", true);
        ChatActivityEnterView chatActivityEnterView = vtcVar.b.a;
        int i = ChatActivityEnterView.Y7;
        chatActivityEnterView.M2(trim, new ow1(chatActivityEnterView, (byte) 21));
    }

    public final void J(float f2, float f3, float f4, float f5) {
        vtc vtcVar = (vtc) this.e;
        int[] iArr = vtcVar.f0;
        int[] iArr2 = vtcVar.e0;
        l7 l7Var = vtcVar.Y;
        if (l7Var == null || vtcVar.L == null) {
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
        vtcVar.L.getLocationInWindow(iArr2);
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
                            sb = ig4.r(trim3);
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
        if (((b5d) this.c) == null) {
            b5d b5dVar = (b5d) ((ArrayDeque) this.b).pollFirst();
            this.c = b5dVar;
            if (b5dVar != null) {
                ?? r2 = 0;
                r2 = 0;
                r2 = 0;
                r2 = 0;
                z4d z4dVar = new z4d(this, b5dVar, r2);
                this.d = z4dVar;
                ol.e3(z4dVar, 10000L);
                s29 s29Var = b5dVar.b;
                String str = s29Var.b;
                String str2 = s29Var.f;
                a5d a5dVar = new a5d(this, b5dVar);
                xs9 k = g5d.k(str);
                byte[] f2 = g5d.f(str2);
                if (k != null && f2 != null) {
                    byte b = 1;
                    try {
                        z = s5d.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        ue4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (g5d.y) {
                            g5d g5dVar = g5d.A;
                            if (g5dVar != null) {
                                g5dVar.q();
                                g5d.A = null;
                            }
                            try {
                                g5d g5dVar2 = new g5d(k, str2, f2);
                                g5d.A = g5dVar2;
                                g5dVar2.x = a5dVar;
                                gs gsVar = gs.f;
                                if (gsVar != null) {
                                    gsVar.d.add(g5dVar2);
                                }
                                g5dVar2.j.execute(new d5d(g5dVar2, b));
                                ol.d3(new d5d(g5dVar2, (byte) 2));
                                r2 = g5d.A.i.getLocalPort();
                            } catch (Exception e) {
                                ue4.g(e, true);
                                g5d g5dVar3 = g5d.A;
                                if (g5dVar3 != null) {
                                    g5dVar3.q();
                                    g5d.A = null;
                                }
                            }
                        }
                    }
                }
                b5dVar.d = r2;
                if (r2 == 0) {
                    q(b5dVar);
                }
            }
        }
    }

    public final void a(fs7 fs7Var) {
        ((ArrayList) this.b).add(fs7Var);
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
                c5d c5dVar = new c5d((byte) 10);
                c5dVar.b = new ArrayList((ArrayList) this.b);
                c5dVar.c = new ArrayList((ArrayList) this.c);
                c5dVar.d = (String) this.d;
                c5dVar.e = (String) this.e;
                return c5dVar;
            default:
                return super.clone();
        }
    }

    public final gm0 d(ntc ntcVar) {
        gm0 gm0Var;
        yl0 yl0Var;
        ChatActivityEnterView chatActivityEnterView = ((vtc) this.e).b.a;
        int i = ChatActivityEnterView.Y7;
        ob2 G0 = chatActivityEnterView.G0();
        im0 im0Var = chatActivityEnterView.K1;
        if (im0Var == null || G0 == null || (gm0Var = G0.r) == null || (yl0Var = gm0Var.w) == null) {
            return null;
        }
        return im0Var.c(ntcVar, yl0Var, false);
    }

    @Override // tg9
    public final void e() {
        ol.e3(new ng9((bw1) this.b, (Activity) this.c, (rtb) this.d, (s87) this.e, (byte) 2), 200L);
    }

    public final void f(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.d;
        canvas.clipRect(0, 0, i, ol.M(14.66f));
        RectF rectF = ol.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, ol.M(14.66f));
        canvas.saveLayerAlpha(rectF, ds7.d4, 31);
        if (of6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int M = i - ol.M(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            nh3 nh3Var = (nh3) arrayList.get(i2);
            M = np8.B(4.0f, nh3Var.g, M);
            if (M < 0) {
                break;
            }
            if (of6.a0) {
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
                mqb mqbVar = new mqb(cn9.k(size, "+"), 10.0f, ol.o());
                mqbVar.q(mh3Var);
                nh3Var3.c = mqbVar;
                int M2 = ol.M(9.32f);
                mqb mqbVar2 = nh3Var3.c;
                nh3Var3.g = M2 + ((int) mqbVar2.c);
                mqbVar2.h();
                int i3 = wtb.n8;
                nh3Var3.f = i3;
                nh3Var3.e = true;
                nh3Var3.d = wtb.w0(null, i3, false);
                this.e = nh3Var3;
                nh3Var2 = nh3Var3;
            }
            if (of6.a0) {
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

    @Override // tg9
    public final void g() {
        ol.e3(new gn1((bw1) this.b, (s87) this.e, (byte) 8), 200L);
    }

    @Override // d29
    public final Object get() {
        switch (this.a) {
            case 5:
                return new zl4((bl4) ((iu5) this.b).a, (nga) ((c29) this.c).get(), (jz2) ((iu5) this.d).a, (lga) ((c29) this.e).get());
            default:
                return new gea((Executor) ((d29) this.b).get(), (mx9) ((d29) this.c).get(), (no3) ((xs9) this.d).get(), (mx9) ((d29) this.e).get());
        }
    }

    @Override // tg9
    public final void j() {
        bw1 bw1Var = (bw1) this.b;
        bw1Var.showDialog(new cq8((e) bw1Var, 3, true));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f2  */
    @Override // p99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(View view, ea9 ea9Var, boolean z, boolean z2) {
        float f2;
        float f3;
        fa9 fa9Var;
        ca9 k;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        fa9 fa9Var2;
        ca9 k2;
        float f8;
        int i2;
        float f9;
        float f10 = 0.0f;
        switch (this.a) {
            case 12:
                bw1 bw1Var = (bw1) this.b;
                gg0 L6 = bw1Var.L6(((s87) this.c).e1(), true);
                if (L6 instanceof ld2) {
                    fa9 fa9Var3 = ((ld2) L6).O;
                    ca9 k3 = fa9Var3.k(ea9Var);
                    if (k3 == null) {
                        f5 = 0.0f;
                        f2 = f10;
                        f3 = f5;
                        bw1Var.wb(L6, (s87) this.c, (q99) this.d, view, f2, f3, ea9Var, false, (ea9Var == null && ea9Var.a) ? true : z, z2, false);
                        ((on8) this.e).b(false);
                        break;
                    } else {
                        f10 = fa9Var3.b + k3.w + (k3.z / 2.0f);
                        f4 = fa9Var3.c + k3.x;
                        i = k3.A;
                    }
                } else if (!(L6 instanceof em1) || (k = (fa9Var = ((em1) L6).F0).k(ea9Var)) == null) {
                    f2 = 0.0f;
                    f3 = 0.0f;
                    bw1Var.wb(L6, (s87) this.c, (q99) this.d, view, f2, f3, ea9Var, false, (ea9Var == null && ea9Var.a) ? true : z, z2, false);
                    ((on8) this.e).b(false);
                } else {
                    f10 = fa9Var.b + k.w + (k.z / 2.0f);
                    f4 = fa9Var.c + k.x;
                    i = k.A;
                }
                f5 = (i / 2.0f) + f4;
                f2 = f10;
                f3 = f5;
                bw1Var.wb(L6, (s87) this.c, (q99) this.d, view, f2, f3, ea9Var, false, (ea9Var == null && ea9Var.a) ? true : z, z2, false);
                ((on8) this.e).b(false);
                break;
            default:
                bw1 bw1Var2 = (bw1) this.b;
                gg0 L62 = bw1Var2.L6(((s87) this.c).e1(), true);
                if (L62 instanceof ld2) {
                    fa9 fa9Var4 = ((ld2) L62).O;
                    ca9 k4 = fa9Var4.k(ea9Var);
                    if (k4 == null) {
                        f9 = 0.0f;
                        f6 = f10;
                        f7 = f9;
                        bw1Var2.wb(L62, (s87) this.c, (q99) this.d, view, f6, f7, ea9Var, false, (ea9Var == null && ea9Var.a) ? true : z, z2, false);
                        ((izb) this.e).b(false);
                        break;
                    } else {
                        f10 = fa9Var4.b + k4.w + (k4.z / 2.0f);
                        f8 = fa9Var4.c + k4.x;
                        i2 = k4.A;
                    }
                } else if (!(L62 instanceof em1) || (k2 = (fa9Var2 = ((em1) L62).F0).k(ea9Var)) == null) {
                    f6 = 0.0f;
                    f7 = 0.0f;
                    bw1Var2.wb(L62, (s87) this.c, (q99) this.d, view, f6, f7, ea9Var, false, (ea9Var == null && ea9Var.a) ? true : z, z2, false);
                    ((izb) this.e).b(false);
                } else {
                    f10 = fa9Var2.b + k2.w + (k2.z / 2.0f);
                    f8 = fa9Var2.c + k2.x;
                    i2 = k2.A;
                }
                f9 = (i2 / 2.0f) + f8;
                f6 = f10;
                f7 = f9;
                bw1Var2.wb(L62, (s87) this.c, (q99) this.d, view, f6, f7, ea9Var, false, (ea9Var == null && ea9Var.a) ? true : z, z2, false);
                ((izb) this.e).b(false);
                break;
        }
    }

    @Override // p99
    public final boolean l() {
        byte b = this.a;
        return true;
    }

    @Override // p99
    public final boolean m() {
        byte b = this.a;
        return false;
    }

    public final void n(qs7 qs7Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.b).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.b).size());
            ArrayList arrayList2 = (ArrayList) this.b;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                fs7 fs7Var = (fs7) obj;
                IconCompat a = fs7Var.a();
                boolean z = fs7Var.d;
                Bundle bundle2 = fs7Var.a;
                Notification.Action.Builder a2 = bt7.a(a != null ? iwe.a(a, null) : null, fs7Var.h, fs7Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    ct7.a(a2, z);
                }
                if (i2 >= 31) {
                    dt7.a(a2, false);
                }
                at7.a(a2, bundle3);
                cf9[] cf9VarArr = fs7Var.c;
                if (cf9VarArr != null) {
                    for (RemoteInput remoteInput : cf9.a(cf9VarArr)) {
                        at7.b(a2, remoteInput);
                    }
                }
                arrayList.add(at7.c(a2));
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
        Bundle bundle4 = qs7Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            qs7Var.v = bundle4;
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
            ue4.g(e, true);
        }
        return TextUtils.join("", arrayList);
    }

    @Override // p99
    public final void p(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
        byte b = this.a;
    }

    public final void q(b5d b5dVar) {
        if (((b5d) this.c) != b5dVar) {
            return;
        }
        z4d z4dVar = (z4d) this.d;
        if (z4dVar != null) {
            ol.r(z4dVar);
            this.d = null;
        }
        z4d z4dVar2 = (z4d) this.e;
        if (z4dVar2 != null) {
            ol.r(z4dVar2);
            this.e = null;
        }
        synchronized (g5d.y) {
            g5d g5dVar = g5d.A;
            if (g5dVar != null) {
                g5dVar.q();
                g5d.A = null;
            }
        }
        this.c = null;
        b5dVar.c.run(-1L);
        L();
    }

    @Override // p99
    public final void r() {
        byte b = this.a;
    }

    public final float s() {
        l7 l7Var = ((vtc) this.e).Y;
        if (l7Var == null) {
            return -1.0f;
        }
        if (l7Var.getLayout() != null) {
            return l7Var.getLayout().getHeight();
        }
        return 0.0f;
    }

    public final ox3 t() {
        ChatActivityEnterView chatActivityEnterView = ((vtc) this.e).b.a;
        long j = chatActivityEnterView.p7;
        if (j == 0) {
            return null;
        }
        if (chatActivityEnterView.R6 != j) {
            chatActivityEnterView.R6 = j;
            TLRPC.TL_availableEffect Z0 = yg7.s1(chatActivityEnterView.R).Z0(chatActivityEnterView.p7);
            chatActivityEnterView.S6 = Z0 != null ? sx3.g(Z0.emoticon) : null;
        }
        return chatActivityEnterView.S6;
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                return ((fj4) this.e).toString();
            default:
                return super.toString();
        }
    }

    @Override // p99
    public final boolean u() {
        byte b = this.a;
        return false;
    }

    public final boolean v(RectF rectF, boolean z) {
        char c;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        vtc vtcVar = (vtc) this.e;
        if (vtcVar.L != null) {
            ChatActivityEnterView chatActivityEnterView = vtcVar.b.a;
            osa osaVar = chatActivityEnterView.b2;
            RectF rectF2 = chatActivityEnterView.G4;
            if (osaVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr3);
                osaVar.getLocationInWindow(iArr4);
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
                vtcVar.L.getLocationInWindow(iArr2);
                ((ViewGroup) this.d).getLocationInWindow(iArr);
                rectF.offset(iArr[c] - iArr2[c], iArr[1] - iArr2[1]);
                return true;
            }
        }
        return false;
    }

    public final float w() {
        bw1 bw1Var = ((vtc) this.e).b.a.E3;
        if (bw1Var == null) {
            return 0.0f;
        }
        if (bw1Var.T8 != null) {
            return bw1Var.d9 * 0.2f;
        }
        return bw1Var.Z8 * (bw1Var.b9 != null ? bw1Var.c9 : 1.0f);
    }

    public final float x() {
        vy1 vy1Var = ((vtc) this.e).b.a.F0;
        return vy1Var != null ? vy1Var.getTextSize() : ol.M(18.0f);
    }

    public final boolean y() {
        bw1 bw1Var = ((vtc) this.e).b.a.E3;
        return bw1Var == null || !bw1Var.y();
    }

    public final boolean z() {
        return DictationAsr.J() && DictationAsr.L().length > 0;
    }

    private final void E() {
    }

    private final void F() {
    }

    public /* synthetic */ c5d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ c5d(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public c5d(rz2 rz2Var, ka3 ka3Var, jj1 jj1Var) {
        this.a = (byte) 14;
        this.b = rz2Var;
        this.c = jj1Var;
        this.d = m2e.a(ConnectionsManager.DEFAULT_DATACENTER_ID, null, 6);
        this.e = new rfd((byte) 7);
        az5 az5Var = (az5) rz2Var.c().get(jj5.c);
        if (az5Var != null) {
            az5Var.invokeOnCompletion(new dn7(ka3Var, this, (byte) 1));
        }
    }

    public /* synthetic */ c5d(byte b, boolean z) {
        this.a = b;
    }

    public c5d(mh3 mh3Var) {
        this.a = (byte) 4;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = null;
        this.b = mh3Var;
    }

    public c5d(byte b) {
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

    public c5d(Context context) {
        this.a = (byte) 2;
        this.b = context != null ? context.getApplicationContext() : null;
        this.d = wk7.b;
        if (context == null) {
            this.e = q00.f;
        }
    }

    public c5d(g93 g93Var, m93 m93Var, g38 g38Var) {
        this.a = (byte) 11;
        this.b = g93Var;
        this.c = m93Var;
        this.d = g38Var;
    }

    public c5d(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = new SparseBooleanArray();
        this.c = new bt(0);
        int size = arrayList.size();
        int i = TLObject.FLAG_31;
        t28 t28Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            t28 t28Var2 = (t28) arrayList.get(i2);
            int i3 = t28Var2.e;
            if (i3 > i) {
                t28Var = t28Var2;
                i = i3;
            }
        }
        this.e = t28Var;
    }

    public c5d(String str) {
        this.a = (byte) 18;
        this.b = new ArrayList();
        this.d = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
        this.e = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
        this.c = str;
    }

    public c5d(se9 se9Var, co7 co7Var, sp4 sp4Var, co7 co7Var2) {
        Object obj;
        this.a = (byte) 9;
        if (se9Var != null) {
            obj = is5.q(se9Var);
        } else {
            gs5 gs5Var = is5.b;
            obj = se9.e;
        }
        this.b = obj;
        this.c = co7Var;
        this.d = sp4Var;
        this.e = co7Var2;
    }

    public c5d(vtc vtcVar, ViewGroup viewGroup) {
        this.a = (byte) 17;
        this.e = vtcVar;
        this.d = viewGroup;
        this.b = new int[2];
        this.c = new int[2];
    }

    private final void h(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    private final void i(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
