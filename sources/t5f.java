// default package

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewGroup;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.Inflater;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class t5f implements ie9, b38, uyb, ws9, je9 {
    public static volatile t5f f;
    public static final ie8 h = new ie8();
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public t5f(File file) {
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
        hashMap.putAll(K(bufferedReader));
        uv6 uv6Var = (uv6) hashMap.get("content-type");
        String str = uv6Var == null ? null : (String) uv6Var.b.get("boundary");
        if (str != null) {
            int length = str.length() + 2;
            tv6 tv6Var = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                if (readLine.length() == length && readLine.substring(2).equals(str)) {
                    if (tv6Var != null) {
                        tv6Var.d = (jArr[0] - length) - 2;
                        arrayList.add(tv6Var);
                        uv6 uv6Var2 = (uv6) tv6Var.a.get("content-location");
                        hashMap2.put(uv6Var2 == null ? null : uv6Var2.a, tv6Var);
                    }
                    tv6Var = new tv6();
                    tv6Var.b = (File) this.b;
                    tv6Var.a.putAll(K(bufferedReader));
                    tv6Var.c = jArr[0];
                }
            }
            if (tv6Var != null && tv6Var.c != 0 && tv6Var.d != 0) {
                arrayList.add(tv6Var);
                uv6 uv6Var3 = (uv6) tv6Var.a.get("content-location");
                hashMap2.put(uv6Var3 != null ? uv6Var3.a : null, tv6Var);
            }
        }
        bufferedReader.close();
    }

    public static boolean C() {
        return kq7.g1().getBoolean("voice_field_save_text", true);
    }

    public static void d(String str, String str2, HashMap hashMap) {
        uv6 uv6Var = new uv6();
        String[] split = str2.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                int indexOf = trim.indexOf(61);
                if (i == 0 || indexOf < 0) {
                    uv6Var.a = trim;
                } else {
                    String trim2 = trim.substring(0, indexOf).trim();
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (trim3.length() >= 2 && trim3.charAt(0) == '\"' && trim3.charAt(trim3.length() - 1) == '\"') {
                        trim3 = sw2.n(1, 1, trim3);
                    }
                    uv6Var.b.put(trim2, trim3);
                }
            }
        }
        hashMap.put(str.trim().toLowerCase(), uv6Var);
    }

    public final boolean A() {
        rx1 rx1Var = ((lue) this.e).b.a.H3;
        if (rx1Var == null) {
            return false;
        }
        if (rx1Var.p9 != null) {
            return true;
        }
        Dialog visibleDialog = rx1Var.getVisibleDialog();
        return visibleDialog != null && visibleDialog.isShowing();
    }

    public final boolean B() {
        return ((ArrayList) this.d).isEmpty();
    }

    public final boolean D(i9 i9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.b).onActionItemClicked(n(i9Var), new pf7((Context) this.c, (wzb) menuItem));
    }

    public final boolean E(i9 i9Var, hf7 hf7Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.b;
        rzb n = n(i9Var);
        x4b x4bVar = (x4b) this.e;
        Menu menu = (Menu) x4bVar.get(hf7Var);
        if (menu == null) {
            menu = new fg7((Context) this.c, hf7Var);
            x4bVar.put(hf7Var, menu);
        }
        return callback.onCreateActionMode(n, menu);
    }

    public final void F(float f2) {
        ChatActivityEnterView chatActivityEnterView = ((lue) this.e).b.a;
        if (Math.abs(chatActivityEnterView.h6 - f2) >= 0.002f) {
            chatActivityEnterView.h6 = f2;
            if (chatActivityEnterView.G2 == null || Float.isNaN(f2)) {
                return;
            }
            chatActivityEnterView.G2.setAlpha(chatActivityEnterView.j6 * chatActivityEnterView.h6);
        }
    }

    public final void G(float f2, float f3) {
        bue bueVar;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        lue lueVar = (lue) this.e;
        c cVar = lueVar.b;
        bue bueVar2 = lueVar.R;
        boolean z = (bueVar2 == null || bueVar2.T) ? false : true;
        if (Float.isNaN(f2) || (bueVar = lueVar.R) == null || (lueVar.c == 0 && !z)) {
            cVar.g(Float.NaN, 0.0f);
            return;
        }
        bueVar.getLocationInWindow(iArr2);
        ((ViewGroup) this.d).getLocationInWindow(iArr);
        cVar.g((f2 + iArr2[1]) - iArr[1], f3);
    }

    public final void H(float f2) {
        lue lueVar = (lue) this.e;
        n7 n7Var = lueVar.e0;
        if (n7Var == null || Math.abs(n7Var.getAlpha() - f2) <= 0.002f) {
            return;
        }
        lueVar.e0.setAlpha(f2);
    }

    public final void I(float f2, float f3, float f4, float f5) {
        lue lueVar = (lue) this.e;
        int[] iArr = lueVar.l0;
        int[] iArr2 = lueVar.k0;
        n7 n7Var = lueVar.e0;
        if (n7Var == null || lueVar.R == null) {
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
        lueVar.R.getLocationInWindow(iArr2);
        n7Var.getLocationInWindow(iArr);
        float translationX = iArr[0] - n7Var.getTranslationX();
        float translationY = iArr[1] - n7Var.getTranslationY();
        n7Var.setTranslationX((iArr2[0] + f2) - translationX);
        n7Var.setTranslationY((iArr2[1] + f3) - translationY);
    }

    public final yv3 J(String str) {
        if (str == null) {
            yaf.i("input must not be null");
            return null;
        }
        cw3 cw3Var = new cw3((ArrayList) this.b, (a26) this.d, (ArrayList) this.c);
        int i = 0;
        while (true) {
            int length = str.length();
            int i2 = i;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                char charAt = str.charAt(i2);
                if (charAt == '\n' || charAt == '\r') {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                break;
            }
            cw3Var.i(str.substring(i, i2));
            i = i2 + 1;
            if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                i = i2 + 2;
            }
        }
        if (str.length() > 0 && (i == 0 || i < str.length())) {
            cw3Var.i(str.substring(i));
        }
        cw3Var.f(cw3Var.n);
        z16 y = cw3Var.j.y(new ti4(cw3Var.k, cw3Var.m, (byte) 8));
        Iterator it = cw3Var.o.iterator();
        while (it.hasNext()) {
            ((x1) it.next()).g(y);
        }
        yv3 yv3Var = (yv3) cw3Var.l.b;
        Iterator it2 = ((ArrayList) this.e).iterator();
        if (it2.hasNext()) {
            throw qz6.k(it2);
        }
        return yv3Var;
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
                            sb = kl4.s(trim3);
                            str = trim2;
                        } else {
                            d(trim2, trim3, hashMap);
                        }
                    }
                } else {
                    sb.append(trim);
                    if (!trim.endsWith(";")) {
                        break;
                    }
                }
            }
            d(str, sb.toString(), hashMap);
        }
        if (str != null && sb != null) {
            d(str, sb.toString(), hashMap);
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
        if (((s5f) this.c) == null) {
            s5f s5fVar = (s5f) ((ArrayDeque) this.b).pollFirst();
            this.c = s5fVar;
            if (s5fVar != null) {
                ?? r2 = 0;
                r2 = 0;
                r2 = 0;
                r2 = 0;
                q5f q5fVar = new q5f(this, s5fVar, r2);
                this.d = q5fVar;
                an.i3(q5fVar, 10000L);
                ye9 ye9Var = s5fVar.b;
                String str = ye9Var.b;
                String str2 = ye9Var.f;
                r5f r5fVar = new r5f(this, s5fVar);
                ws3 k = x5f.k(str);
                byte[] f2 = x5f.f(str2);
                if (k != null && f2 != null) {
                    byte b = 1;
                    try {
                        z = k6f.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        mk4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (x5f.y) {
                            x5f x5fVar = x5f.A;
                            if (x5fVar != null) {
                                x5fVar.q();
                                x5f.A = null;
                            }
                            try {
                                x5f x5fVar2 = new x5f(k, str2, f2);
                                x5f.A = x5fVar2;
                                x5fVar2.x = r5fVar;
                                tt ttVar = tt.f;
                                if (ttVar != null) {
                                    ttVar.d.add(x5fVar2);
                                }
                                x5fVar2.j.execute(new u5f(x5fVar2, b));
                                an.h3(new u5f(x5fVar2, (byte) 2));
                                r2 = x5f.A.i.getLocalPort();
                            } catch (Exception e) {
                                mk4.g(e, true);
                                x5f x5fVar3 = x5f.A;
                                if (x5fVar3 != null) {
                                    x5fVar3.q();
                                    x5f.A = null;
                                }
                            }
                        }
                    }
                }
                s5fVar.d = r2;
                if (r2 == 0) {
                    l(s5fVar);
                }
            }
        }
    }

    public final void M(int i, paa paaVar) {
        SparseArray sparseArray = (SparseArray) this.c;
        String str = ghe.a;
        i4h.p("Exactly one SampleExporter can be added for each track type.", !(sparseArray.indexOfKey(i) >= 0));
        sparseArray.put(i, paaVar);
    }

    public final synchronized void N(Exception exc) {
        CountDownLatch countDownLatch = (CountDownLatch) this.b;
        if (countDownLatch == null || ((ArrayList) this.c) == null) {
            throw new IllegalStateException("Cannot set exception before awaiting!");
        }
        if (((Exception) this.e) == null) {
            this.e = exc;
        }
        countDownLatch.countDown();
    }

    public final synchronized void O(c7b c7bVar, Socket socket) {
        ArrayList arrayList;
        if (((CountDownLatch) this.b) == null || (arrayList = (ArrayList) this.c) == null) {
            throw new IllegalStateException("Cannot set socket before awaiting!");
        }
        if (((Socket) this.d) == null) {
            this.d = socket;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                c7b c7bVar2 = (c7b) obj;
                if (c7bVar2 != c7bVar) {
                    c7bVar2.a(new InterruptedException());
                    c7bVar2.interrupt();
                }
            }
        } else {
            try {
                socket.close();
            } catch (IOException unused) {
            }
        }
        ((CountDownLatch) this.b).countDown();
    }

    @Override // b38
    public final void a() {
        kx7 kx7Var = (kx7) this.d;
        if (((a38) this.c) == null) {
            return;
        }
        t5f t5fVar = (t5f) this.e;
        if (t5fVar != null) {
            t5fVar.a();
            this.e = null;
        }
        int i = kx7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            e38 e38Var = (e38) this.b;
            a38 a38Var = (a38) this.c;
            if (i2 < 0 || i2 >= kx7Var.b) {
                po6.h(kx7Var.b - 1, ayb.l(i2, "Index ", " must be in 0.."));
                return;
            }
            e38Var.n(a38Var, kx7Var.a[i2]);
        }
        kx7Var.b = 0;
        this.b = null;
        this.c = null;
    }

    public final t5f b(int i) {
        if (((a38) this.c) == null) {
            return this;
        }
        kx7 kx7Var = (kx7) this.d;
        int i2 = kx7Var.b + 1;
        int[] iArr = kx7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            kx7Var.a = iArr;
        }
        int i3 = kx7Var.b;
        iArr[i3] = i;
        kx7Var.b = i3 + 1;
        ((e38) this.b).a((a38) this.c, i);
        return this;
    }

    public final t5f c(int i) {
        if (((a38) this.c) == null) {
            return this;
        }
        t5f t5fVar = (t5f) this.e;
        if (t5fVar == null) {
            t5fVar = new t5f(e38.e(), (a38) this.c);
            this.e = t5fVar;
        }
        t5fVar.b(i);
        return this;
    }

    public final void e(String str, String[] strArr) {
        HashMap hashMap = new HashMap();
        for (String str2 : strArr) {
            hashMap.put(str2, "");
        }
        boolean[] zArr = new boolean[1];
        for (String str3 : str.split(";")) {
            z(str3, hashMap, zArr, 100);
            if (zArr[0]) {
                return;
            }
        }
    }

    @Override // ws9
    public final void f() {
        an.i3(new rs9((e) this.b, (Context) this.c, (krd) this.d, (wy9) this.e, (byte) 2), 200L);
    }

    public final boolean g() {
        ChatActivityEnterView chatActivityEnterView = ((lue) this.e).b.a;
        return (chatActivityEnterView.S || dm3.B(chatActivityEnterView.I3)) ? false : true;
    }

    @Override // je9
    public final Object get() {
        switch (this.a) {
            case 5:
                return new vr4((yq4) ((zo4) this.b).b, (rta) ((ie9) this.c).get(), (c23) ((zo4) this.d).b, (pta) ((ie9) this.e).get());
            default:
                return new ira((Executor) ((je9) this.b).get(), (w9a) ((je9) this.c).get(), (t63) ((sh8) this.d).get(), (w9a) ((je9) this.e).get(), false, (byte) 21);
        }
    }

    public final eo0 h(bue bueVar) {
        eo0 eo0Var;
        wn0 wn0Var;
        ChatActivityEnterView chatActivityEnterView = ((lue) this.e).b.a;
        float f2 = ChatActivityEnterView.s9;
        wd2 I0 = chatActivityEnterView.I0();
        go0 go0Var = chatActivityEnterView.N1;
        if (go0Var == null || I0 == null || (eo0Var = I0.r) == null || (wn0Var = eo0Var.w) == null) {
            return null;
        }
        return go0Var.c(bueVar, wn0Var, false);
    }

    public final void i(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.d;
        canvas.clipRect(0, 0, i, an.M(14.66f));
        RectF rectF = an.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, an.M(14.66f));
        canvas.saveLayerAlpha(rectF, e38.d4, 31);
        if (qo6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int M = i - an.M(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            wl3 wl3Var = (wl3) arrayList.get(i2);
            M = g19.C(4.0f, wl3Var.g, M);
            if (M < 0) {
                break;
            }
            if (qo6.a0) {
                canvas.translate(-wl3Var.g, 0.0f);
                wl3Var.a(canvas);
                canvas.translate(-an.M(4.0f), 0.0f);
            } else {
                wl3Var.a(canvas);
                canvas.translate(an.M(4.0f) + wl3Var.g, 0.0f);
            }
            i2++;
        }
        if (i2 < arrayList.size()) {
            int size = arrayList.size() - i2;
            wl3 wl3Var2 = (wl3) this.e;
            if (wl3Var2 == null || wl3Var2.a != size) {
                vl3 vl3Var = (vl3) this.b;
                wl3 wl3Var3 = new wl3();
                wl3Var3.a = size;
                eod eodVar = new eod(ayb.i(size, "+"), 10.0f, an.o());
                eodVar.q(vl3Var);
                wl3Var3.c = eodVar;
                int M2 = an.M(9.32f);
                eod eodVar2 = wl3Var3.c;
                wl3Var3.g = M2 + ((int) eodVar2.c);
                eodVar2.h();
                int i3 = ord.h8;
                wl3Var3.f = i3;
                wl3Var3.e = true;
                wl3Var3.d = ord.v0(null, i3, false);
                this.e = wl3Var3;
                wl3Var2 = wl3Var3;
            }
            if (qo6.a0) {
                canvas.translate(-wl3Var2.g, 0.0f);
                ((wl3) this.e).a(canvas);
                canvas.translate(-an.M(4.0f), 0.0f);
            } else {
                wl3Var2.a(canvas);
                canvas.translate(an.M(4.0f) + ((wl3) this.e).g, 0.0f);
            }
        }
        canvas.restore();
    }

    @Override // ws9
    public final void j() {
        an.i3(new wg9((e) this.b, (wy9) this.e, (byte) 20), 200L);
    }

    public final String k(String str) {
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
                e(matcher.group(2), matcher.group(1).split(","));
            }
        } catch (Exception e) {
            arrayList.clear();
            mk4.g(e, true);
        }
        return TextUtils.join("", arrayList);
    }

    public final void l(s5f s5fVar) {
        if (((s5f) this.c) != s5fVar) {
            return;
        }
        q5f q5fVar = (q5f) this.d;
        if (q5fVar != null) {
            an.r(q5fVar);
            this.d = null;
        }
        q5f q5fVar2 = (q5f) this.e;
        if (q5fVar2 != null) {
            an.r(q5fVar2);
            this.e = null;
        }
        synchronized (x5f.y) {
            x5f x5fVar = x5f.A;
            if (x5fVar != null) {
                x5fVar.q();
                x5f.A = null;
            }
        }
        this.c = null;
        s5fVar.c.run(-1L);
        L();
    }

    @Override // ws9
    public final void m() {
        e eVar = (e) this.b;
        eVar.showDialog(new w19(eVar, 3, true));
    }

    public final rzb n(i9 i9Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            rzb rzbVar = (rzb) arrayList.get(i);
            if (rzbVar != null && rzbVar.b == i9Var) {
                return rzbVar;
            }
        }
        rzb rzbVar2 = new rzb((Context) this.c, i9Var);
        arrayList.add(rzbVar2);
        return rzbVar2;
    }

    public final float o() {
        n7 n7Var = ((lue) this.e).e0;
        if (n7Var == null) {
            return -1.0f;
        }
        if (n7Var.getLayout() != null) {
            return n7Var.getLayout().getHeight();
        }
        return 0.0f;
    }

    @Override // uyb
    public final /* synthetic */ jyb p(int i, int i2, byte[] bArr) {
        return ayb.d(this, bArr, i2);
    }

    public final boolean q(RectF rectF, boolean z) {
        char c;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        lue lueVar = (lue) this.e;
        if (lueVar.R != null) {
            ChatActivityEnterView chatActivityEnterView = lueVar.b.a;
            b6b b6bVar = chatActivityEnterView.e2;
            RectF rectF2 = chatActivityEnterView.J4;
            if (b6bVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr3);
                b6bVar.getLocationInWindow(iArr4);
                float f2 = iArr3[0] - iArr4[0];
                float f3 = iArr3[1] - iArr4[1];
                if (z) {
                    rectF.set(f2 + 0.0f, 0.0f, (f2 + chatActivityEnterView.getWidth()) - 0.0f, f3);
                    if (rectF.width() > an.M(80.0f)) {
                        c = 0;
                    }
                } else {
                    c = 0;
                    float width = (chatActivityEnterView.getWidth() + f2) - an.M(64.0f);
                    if (chatActivityEnterView.G2 != null && !rectF2.isEmpty() && chatActivityEnterView.G2.getVisibility() == 0) {
                        chatActivityEnterView.G2.getLocationInWindow(new int[2]);
                        width = ((r6[0] - iArr4[0]) + rectF2.left) - an.M(8.0f);
                    }
                    rectF.set(f2, 0.0f, width, f3);
                    if (rectF.width() <= an.M(80.0f)) {
                        return false;
                    }
                }
                lueVar.R.getLocationInWindow(iArr2);
                ((ViewGroup) this.d).getLocationInWindow(iArr);
                rectF.offset(iArr[c] - iArr2[c], iArr[1] - iArr2[1]);
                return true;
            }
        }
        return false;
    }

    public final float r() {
        rx1 rx1Var = ((lue) this.e).b.a.H3;
        if (rx1Var == null) {
            return 0.0f;
        }
        if (rx1Var.a9 != null) {
            return rx1Var.k9 * 0.2f;
        }
        return rx1Var.g9 * (rx1Var.i9 != null ? rx1Var.j9 : 1.0f);
    }

    public final float s() {
        p02 p02Var = ((lue) this.e).b.a.I0;
        return p02Var != null ? p02Var.getTextSize() : an.M(18.0f);
    }

    public final boolean t() {
        rx1 rx1Var = ((lue) this.e).b.a.H3;
        return rx1Var == null || !rx1Var.B();
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                return ((zo4) this.e).toString();
            default:
                return super.toString();
        }
    }

    @Override // uyb
    public final void u(byte[] bArr, int i, int i2, tyb tybVar, fy2 fy2Var) {
        f93 f93Var;
        int i3;
        int i4;
        int i5;
        int D;
        vn8 vn8Var = (vn8) this.d;
        int[] iArr = vn8Var.b;
        te8 te8Var = vn8Var.a;
        te8 te8Var2 = (te8) this.c;
        te8 te8Var3 = (te8) this.b;
        te8Var3.L(i + i2, bArr);
        te8Var3.N(i);
        Inflater inflater = (Inflater) this.e;
        if (inflater == null) {
            inflater = new Inflater();
            this.e = inflater;
        }
        if (ghe.V(te8Var3, te8Var2, inflater)) {
            te8Var3.L(te8Var2.c, te8Var2.a);
        }
        int i6 = 0;
        vn8Var.d = 0;
        vn8Var.e = 0;
        vn8Var.f = 0;
        vn8Var.g = 0;
        vn8Var.h = 0;
        vn8Var.i = 0;
        te8Var.K(0);
        vn8Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (te8Var3.a() >= 3) {
            int i7 = te8Var3.c;
            int A = te8Var3.A();
            int H = te8Var3.H();
            int i8 = te8Var3.b + H;
            if (i8 > i7) {
                te8Var3.N(i7);
                i3 = i6;
                f93Var = null;
            } else {
                char c = 128;
                if (A != 128) {
                    switch (A) {
                        case 20:
                            if (H % 5 == 2) {
                                te8Var3.O(2);
                                Arrays.fill(iArr, i6);
                                int i9 = H / 5;
                                int i10 = i6;
                                while (i10 < i9) {
                                    int A2 = te8Var3.A();
                                    char c2 = c;
                                    double A3 = te8Var3.A();
                                    double A4 = te8Var3.A() - 128;
                                    double A5 = te8Var3.A() - 128;
                                    iArr[A2] = (te8Var3.A() << 24) | (ghe.j((int) ((1.402d * A4) + A3), 0, e38.d4) << 16) | (ghe.j((int) ((A3 - (0.34414d * A5)) - (A4 * 0.71414d)), 0, e38.d4) << 8) | ghe.j((int) ((A5 * 1.772d) + A3), 0, e38.d4);
                                    i10++;
                                    c = c2;
                                    vn8Var = vn8Var;
                                }
                                vn8Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                te8Var3.O(3);
                                int i11 = H - 4;
                                if (((te8Var3.A() & 128) != 0 ? 1 : i6) != 0) {
                                    if (i11 >= 7 && (D = te8Var3.D()) >= 4) {
                                        vn8Var.h = te8Var3.H();
                                        vn8Var.i = te8Var3.H();
                                        te8Var.K(D - 4);
                                        i11 = H - 11;
                                    }
                                }
                                int i12 = te8Var.b;
                                int i13 = te8Var.c;
                                if (i12 < i13 && i11 > 0) {
                                    int min = Math.min(i11, i13 - i12);
                                    te8Var3.k(i12, min, te8Var.a);
                                    te8Var.N(i12 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                vn8Var.d = te8Var3.H();
                                vn8Var.e = te8Var3.H();
                                te8Var3.O(11);
                                vn8Var.f = te8Var3.H();
                                vn8Var.g = te8Var3.H();
                                break;
                            }
                            break;
                    }
                    f93Var = null;
                    i3 = 0;
                } else {
                    if (vn8Var.d == 0 || vn8Var.e == 0 || vn8Var.h == 0 || vn8Var.i == 0 || (i4 = te8Var.c) == 0 || te8Var.b != i4 || !vn8Var.c) {
                        f93Var = null;
                    } else {
                        te8Var.N(0);
                        int i14 = vn8Var.h * vn8Var.i;
                        int[] iArr2 = new int[i14];
                        int i15 = 0;
                        while (i15 < i14) {
                            int A6 = te8Var.A();
                            if (A6 != 0) {
                                i5 = i15 + 1;
                                iArr2[i15] = iArr[A6];
                            } else {
                                int A7 = te8Var.A();
                                if (A7 != 0) {
                                    i5 = ((A7 & 64) == 0 ? A7 & 63 : ((A7 & 63) << 8) | te8Var.A()) + i15;
                                    Arrays.fill(iArr2, i15, i5, (A7 & 128) == 0 ? iArr[0] : iArr[te8Var.A()]);
                                }
                            }
                            i15 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, vn8Var.h, vn8Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = vn8Var.f;
                        float f3 = vn8Var.d;
                        float f4 = f2 / f3;
                        float f5 = vn8Var.g;
                        float f6 = vn8Var.e;
                        f93Var = new f93(null, null, null, createBitmap, f5 / f6, 0, 0, f4, 0, TLObject.FLAG_31, -3.4028235E38f, vn8Var.h / f3, vn8Var.i / f6, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                    }
                    i3 = 0;
                    vn8Var.d = 0;
                    vn8Var.e = 0;
                    vn8Var.f = 0;
                    vn8Var.g = 0;
                    vn8Var.h = 0;
                    vn8Var.i = 0;
                    te8Var.K(0);
                    vn8Var.c = false;
                }
                te8Var3.N(i8);
            }
            if (f93Var != null) {
                arrayList.add(f93Var);
            }
            i6 = i3;
        }
        fy2Var.accept(new i93(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    public final boolean v() {
        return DictationAsr.a0() && DictationAsr.c0().length > 0;
    }

    @Override // uyb
    public final int w() {
        return 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0031, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean x() {
        ArrayList arrayList = (ArrayList) this.b;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    d7e d7eVar = (d7e) arrayList.get(i2);
                    if (d7eVar.b == d7eVar.a.size()) {
                    }
                }
                return true;
            }
            if (((d7e) arrayList.get(i)).b == -1) {
                break;
            }
            i++;
        }
    }

    public final void y(int i, String str, HashMap hashMap) {
        String trim = str.trim();
        if (TextUtils.isEmpty(trim)) {
            return;
        }
        if (trim.charAt(0) == '(') {
            Matcher matcher = p5f.D0.matcher(trim);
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
                        y(i, trim.substring(1, matcher.start()), hashMap);
                        trim = trim.substring(matcher.end()).trim();
                        if (TextUtils.isEmpty(trim)) {
                            return;
                        }
                    }
                }
            }
            if (i2 != 0) {
                throw new Exception(w50.i("Premature end of parens in ", trim));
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
                    y(i - 1, matcher2.group(3), hashMap);
                    String group = matcher2.group(2);
                    if (TextUtils.isEmpty(group)) {
                        hashMap.put(matcher2.group(1), "");
                        return;
                    } else {
                        y(i, group, hashMap);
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
                        d6h.c(trim).toString();
                        return;
                    } catch (Exception unused2) {
                        Locale locale3 = Locale.US;
                        Matcher matcher3 = Pattern.compile("([a-zA-Z_$][a-zA-Z_$0-9]*)\\[(.+)\\]$").matcher(trim);
                        if (matcher3.find()) {
                            matcher3.group(1);
                            y(i - 1, matcher3.group(2), hashMap);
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
                                    e(matcher6.group(3), matcher6.group(2).split(","));
                                }
                            }
                            if (group5 != null) {
                                if (trim.charAt(trim.length() - 1) != ')') {
                                    throw new Exception("last char not ')'");
                                }
                                if (group5.length() != 0) {
                                    for (String str4 : group5.split(",")) {
                                        y(i, str4, hashMap);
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
                            y(i - 1, matcher7.group(2), hashMap);
                            return;
                        }
                        int i4 = 0;
                        while (true) {
                            String[] strArr2 = (String[]) this.d;
                            if (i4 >= strArr2.length) {
                                Locale locale4 = Locale.US;
                                Matcher matcher8 = Pattern.compile("^([a-zA-Z_$][a-zA-Z_$0-9]*)\\(([a-zA-Z0-9_$,]*)\\)$").matcher(trim);
                                if (matcher8.find()) {
                                    k(matcher8.group(1));
                                }
                                throw new Exception("Unsupported JS expression ".concat(trim));
                            }
                            String str5 = strArr2[i4];
                            Locale locale5 = Locale.US;
                            Matcher matcher9 = Pattern.compile("(.+?)" + Pattern.quote(str5) + "(.+)").matcher(trim);
                            if (matcher9.find()) {
                                boolean[] zArr = new boolean[1];
                                int i5 = i - 1;
                                z(matcher9.group(1), hashMap, zArr, i5);
                                if (zArr[0]) {
                                    throw new Exception(qz6.o("Premature left-side return of ", str5, " in ", trim));
                                }
                                z(matcher9.group(2), hashMap, zArr, i5);
                                if (zArr[0]) {
                                    throw new Exception(qz6.o("Premature right-side return of ", str5, " in ", trim));
                                }
                            }
                            i4++;
                        }
                    }
                }
            }
        }
    }

    public final void z(String str, HashMap hashMap, boolean[] zArr, int i) {
        if (i < 0) {
            throw new Exception("recursion limit reached");
        }
        zArr[0] = false;
        String trim = str.trim();
        Matcher matcher = p5f.B0.matcher(trim);
        if (matcher.find()) {
            trim = trim.substring(matcher.group(0).length());
        } else {
            Matcher matcher2 = p5f.C0.matcher(trim);
            if (matcher2.find()) {
                trim = trim.substring(matcher2.group(0).length());
                zArr[0] = true;
            }
        }
        y(i, trim, hashMap);
    }

    @Override // uyb
    public final void reset() {
    }

    public /* synthetic */ t5f(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ t5f(byte b, boolean z) {
        this.a = b;
    }

    public t5f(jq2 jq2Var) {
        this.a = (byte) 12;
        ArrayList arrayList = (ArrayList) jq2Var.d;
        LinkedHashSet linkedHashSet = (LinkedHashSet) jq2Var.e;
        LinkedHashSet linkedHashSet2 = cw3.p;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList2.add(cw3.q.get((Class) it.next()));
        }
        this.b = arrayList2;
        a26 a26Var = (us4) jq2Var.f;
        a26Var = a26Var == null ? new vqh((byte) 23) : a26Var;
        this.d = a26Var;
        this.e = (ArrayList) jq2Var.c;
        ArrayList arrayList3 = (ArrayList) jq2Var.b;
        this.c = arrayList3;
        a26Var.y(new ti4(arrayList3, Collections.EMPTY_MAP, (byte) 8));
    }

    public t5f(vl3 vl3Var) {
        this.a = (byte) 4;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = null;
        this.b = vl3Var;
    }

    public t5f(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.d = new ArrayList();
                this.e = new ArrayList();
                break;
            case 13:
                this.b = new te8();
                this.c = new te8();
                this.d = new vn8();
                break;
            default:
                this.b = new ArrayDeque();
                break;
        }
    }

    public t5f(Typeface typeface, qt7 qt7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.a = (byte) 10;
        this.e = typeface;
        this.b = qt7Var;
        this.d = new st7(1024);
        int a = qt7Var.a(6);
        if (a != 0) {
            int i5 = a + qt7Var.a;
            i = qt7Var.b.getInt(qt7Var.b.getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.c = new char[i << 1];
        int a2 = qt7Var.a(6);
        if (a2 != 0) {
            int i6 = a2 + qt7Var.a;
            i2 = qt7Var.b.getInt(qt7Var.b.getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            o44 o44Var = new o44(this, i7);
            pt7 b = o44Var.b();
            int a3 = b.a(4);
            Character.toChars(a3 != 0 ? b.b.getInt(a3 + b.a) : 0, (char[]) this.c, i7 << 1);
            pt7 b2 = o44Var.b();
            int a4 = b2.a(16);
            if (a4 != 0) {
                int i8 = a4 + b2.a;
                i3 = b2.b.getInt(b2.b.getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            if (i3 > 0) {
                st7 st7Var = (st7) this.d;
                pt7 b3 = o44Var.b();
                int a5 = b3.a(16);
                if (a5 != 0) {
                    int i9 = a5 + b3.a;
                    i4 = b3.b.getInt(b3.b.getInt(i9) + i9);
                } else {
                    i4 = 0;
                }
                st7Var.a(o44Var, 0, i4 - 1);
            } else {
                po6.j("invalid metadata codepoint length");
                throw null;
            }
        }
    }

    public t5f(zo4 zo4Var, Object obj, Object obj2, Object[] objArr) {
        this.a = (byte) 7;
        this.e = zo4Var;
        this.b = obj;
        this.c = obj2;
        this.d = objArr;
    }

    public t5f(Context context) {
        this.a = (byte) 2;
        this.b = context != null ? context.getApplicationContext() : null;
        this.d = yhg.a;
        if (context == null) {
            this.e = f20.f;
        }
    }

    public t5f(Context context, ActionMode.Callback callback) {
        this.a = (byte) 17;
        this.c = context;
        this.b = callback;
        this.d = new ArrayList();
        this.e = new x4b(0);
    }

    public t5f(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = new SparseBooleanArray();
        this.c = new pu(0);
        int size = arrayList.size();
        int i = TLObject.FLAG_31;
        ke8 ke8Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            ke8 ke8Var2 = (ke8) arrayList.get(i2);
            int i3 = ke8Var2.e;
            if (i3 > i) {
                ke8Var = ke8Var2;
                i = i3;
            }
        }
        this.e = ke8Var;
    }

    public t5f(String str) {
        this.a = (byte) 20;
        this.b = new ArrayList();
        this.d = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
        this.e = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
        this.c = str;
    }

    public t5f(lue lueVar, ViewGroup viewGroup) {
        this.a = (byte) 19;
        this.e = lueVar;
        this.d = viewGroup;
        this.b = new int[2];
        this.c = new int[2];
    }

    public t5f(e38 e38Var, a38 a38Var) {
        this.a = (byte) 11;
        kx7 kx7Var = new kx7();
        kx7Var.a = new int[16];
        this.d = kx7Var;
        this.b = e38Var;
        this.c = a38Var;
    }

    public t5f(vv2 vv2Var) {
        this.a = (byte) 18;
        this.b = new ArrayList();
        for (int i = 0; i < vv2Var.b.size(); i++) {
            ((ArrayList) this.b).add(new d7e());
        }
        this.c = new SparseArray();
        this.d = new SparseBooleanArray();
        this.e = new SparseIntArray();
    }

    public t5f(w5e w5eVar, boolean[] zArr) {
        this.a = (byte) 14;
        this.b = w5eVar;
        this.c = zArr;
        int i = w5eVar.a;
        this.d = new boolean[i];
        this.e = new boolean[i];
    }
}
