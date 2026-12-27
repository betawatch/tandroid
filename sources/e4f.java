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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class e4f implements id9, n28, nxb, xr9, jd9 {
    public static volatile e4f f;
    public static final id8 h = new id8();
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public e4f(File file) {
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
        sv6 sv6Var = (sv6) hashMap.get("content-type");
        String str = sv6Var == null ? null : (String) sv6Var.b.get("boundary");
        if (str != null) {
            int length = str.length() + 2;
            rv6 rv6Var = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                if (readLine.length() == length && readLine.substring(2).equals(str)) {
                    if (rv6Var != null) {
                        rv6Var.d = (jArr[0] - length) - 2;
                        arrayList.add(rv6Var);
                        sv6 sv6Var2 = (sv6) rv6Var.a.get("content-location");
                        hashMap2.put(sv6Var2 == null ? null : sv6Var2.a, rv6Var);
                    }
                    rv6Var = new rv6();
                    rv6Var.b = (File) this.b;
                    rv6Var.a.putAll(K(bufferedReader));
                    rv6Var.c = jArr[0];
                }
            }
            if (rv6Var != null && rv6Var.c != 0 && rv6Var.d != 0) {
                arrayList.add(rv6Var);
                sv6 sv6Var3 = (sv6) rv6Var.a.get("content-location");
                hashMap2.put(sv6Var3 != null ? sv6Var3.a : null, rv6Var);
            }
        }
        bufferedReader.close();
    }

    public static boolean C() {
        return wp7.g1().getBoolean("voice_field_save_text", true);
    }

    public static void d(String str, String str2, HashMap hashMap) {
        sv6 sv6Var = new sv6();
        String[] split = str2.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                int indexOf = trim.indexOf(61);
                if (i == 0 || indexOf < 0) {
                    sv6Var.a = trim;
                } else {
                    String trim2 = trim.substring(0, indexOf).trim();
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (trim3.length() >= 2 && trim3.charAt(0) == '\"' && trim3.charAt(trim3.length() - 1) == '\"') {
                        trim3 = rw2.n(1, 1, trim3);
                    }
                    sv6Var.b.put(trim2, trim3);
                }
            }
        }
        hashMap.put(str.trim().toLowerCase(), sv6Var);
    }

    public final boolean A() {
        qx1 qx1Var = ((xse) this.e).b.a.H3;
        if (qx1Var == null) {
            return false;
        }
        if (qx1Var.p9 != null) {
            return true;
        }
        Dialog visibleDialog = qx1Var.getVisibleDialog();
        return visibleDialog != null && visibleDialog.isShowing();
    }

    public final boolean B() {
        return ((ArrayList) this.d).isEmpty();
    }

    public final boolean D(i9 i9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.b).onActionItemClicked(n(i9Var), new bf7((Context) this.c, (pyb) menuItem));
    }

    public final boolean E(i9 i9Var, te7 te7Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.b;
        kyb n = n(i9Var);
        y3b y3bVar = (y3b) this.e;
        Menu menu = (Menu) y3bVar.get(te7Var);
        if (menu == null) {
            menu = new rf7((Context) this.c, te7Var);
            y3bVar.put(te7Var, menu);
        }
        return callback.onCreateActionMode(n, menu);
    }

    public final void F(float f2) {
        ChatActivityEnterView chatActivityEnterView = ((xse) this.e).b.a;
        if (Math.abs(chatActivityEnterView.h6 - f2) >= 0.002f) {
            chatActivityEnterView.h6 = f2;
            if (chatActivityEnterView.G2 == null || Float.isNaN(f2)) {
                return;
            }
            chatActivityEnterView.G2.setAlpha(chatActivityEnterView.j6 * chatActivityEnterView.h6);
        }
    }

    public final void G(float f2, float f3) {
        mse mseVar;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        xse xseVar = (xse) this.e;
        c cVar = xseVar.b;
        mse mseVar2 = xseVar.R;
        boolean z = (mseVar2 == null || mseVar2.T) ? false : true;
        if (Float.isNaN(f2) || (mseVar = xseVar.R) == null || (xseVar.c == 0 && !z)) {
            cVar.g(Float.NaN, 0.0f);
            return;
        }
        mseVar.getLocationInWindow(iArr2);
        ((ViewGroup) this.d).getLocationInWindow(iArr);
        cVar.g((f2 + iArr2[1]) - iArr[1], f3);
    }

    public final void H(float f2) {
        xse xseVar = (xse) this.e;
        n7 n7Var = xseVar.e0;
        if (n7Var == null || Math.abs(n7Var.getAlpha() - f2) <= 0.002f) {
            return;
        }
        xseVar.e0.setAlpha(f2);
    }

    public final void I(float f2, float f3, float f4, float f5) {
        xse xseVar = (xse) this.e;
        int[] iArr = xseVar.l0;
        int[] iArr2 = xseVar.k0;
        n7 n7Var = xseVar.e0;
        if (n7Var == null || xseVar.R == null) {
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
        xseVar.R.getLocationInWindow(iArr2);
        n7Var.getLocationInWindow(iArr);
        float translationX = iArr[0] - n7Var.getTranslationX();
        float translationY = iArr[1] - n7Var.getTranslationY();
        n7Var.setTranslationX((iArr2[0] + f2) - translationX);
        n7Var.setTranslationY((iArr2[1] + f3) - translationY);
    }

    public final xv3 J(String str) {
        if (str == null) {
            j9f.i("input must not be null");
            return null;
        }
        bw3 bw3Var = new bw3((ArrayList) this.b, (y16) this.d, (ArrayList) this.c);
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
            bw3Var.i(str.substring(i, i2));
            i = i2 + 1;
            if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                i = i2 + 2;
            }
        }
        if (str.length() > 0 && (i == 0 || i < str.length())) {
            bw3Var.i(str.substring(i));
        }
        bw3Var.f(bw3Var.n);
        x16 y = bw3Var.j.y(new si4(bw3Var.k, bw3Var.m, (byte) 8));
        Iterator it = bw3Var.o.iterator();
        while (it.hasNext()) {
            ((x1) it.next()).g(y);
        }
        xv3 xv3Var = (xv3) bw3Var.l.b;
        Iterator it2 = ((ArrayList) this.e).iterator();
        if (it2.hasNext()) {
            throw cz6.k(it2);
        }
        return xv3Var;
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
                            sb = jl4.s(trim3);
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
        if (((d4f) this.c) == null) {
            d4f d4fVar = (d4f) ((ArrayDeque) this.b).pollFirst();
            this.c = d4fVar;
            if (d4fVar != null) {
                ?? r2 = 0;
                r2 = 0;
                r2 = 0;
                r2 = 0;
                b4f b4fVar = new b4f(this, d4fVar, r2);
                this.d = b4fVar;
                an.i3(b4fVar, 10000L);
                yd9 yd9Var = d4fVar.b;
                String str = yd9Var.b;
                String str2 = yd9Var.f;
                c4f c4fVar = new c4f(this, d4fVar);
                vs3 k = i4f.k(str);
                byte[] f2 = i4f.f(str2);
                if (k != null && f2 != null) {
                    byte b = 1;
                    try {
                        z = v4f.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        lk4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (i4f.y) {
                            i4f i4fVar = i4f.A;
                            if (i4fVar != null) {
                                i4fVar.q();
                                i4f.A = null;
                            }
                            try {
                                i4f i4fVar2 = new i4f(k, str2, f2);
                                i4f.A = i4fVar2;
                                i4fVar2.x = c4fVar;
                                tt ttVar = tt.f;
                                if (ttVar != null) {
                                    ttVar.d.add(i4fVar2);
                                }
                                i4fVar2.j.execute(new f4f(i4fVar2, b));
                                an.h3(new f4f(i4fVar2, (byte) 2));
                                r2 = i4f.A.i.getLocalPort();
                            } catch (Exception e) {
                                lk4.g(e, true);
                                i4f i4fVar3 = i4f.A;
                                if (i4fVar3 != null) {
                                    i4fVar3.q();
                                    i4f.A = null;
                                }
                            }
                        }
                    }
                }
                d4fVar.d = r2;
                if (r2 == 0) {
                    l(d4fVar);
                }
            }
        }
    }

    public final void M(int i, q9a q9aVar) {
        SparseArray sparseArray = (SparseArray) this.c;
        String str = ufe.a;
        v2h.p("Exactly one SampleExporter can be added for each track type.", !(sparseArray.indexOfKey(i) >= 0));
        sparseArray.put(i, q9aVar);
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

    public final synchronized void O(d6b d6bVar, Socket socket) {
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
                d6b d6bVar2 = (d6b) obj;
                if (d6bVar2 != d6bVar) {
                    d6bVar2.a(new InterruptedException());
                    d6bVar2.interrupt();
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

    @Override // n28
    public final void a() {
        ww7 ww7Var = (ww7) this.d;
        if (((m28) this.c) == null) {
            return;
        }
        e4f e4fVar = (e4f) this.e;
        if (e4fVar != null) {
            e4fVar.a();
            this.e = null;
        }
        int i = ww7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            q28 q28Var = (q28) this.b;
            m28 m28Var = (m28) this.c;
            if (i2 < 0 || i2 >= ww7Var.b) {
                no6.h(ww7Var.b - 1, uwb.l(i2, "Index ", " must be in 0.."));
                return;
            }
            q28Var.n(m28Var, ww7Var.a[i2]);
        }
        ww7Var.b = 0;
        this.b = null;
        this.c = null;
    }

    public final e4f b(int i) {
        if (((m28) this.c) == null) {
            return this;
        }
        ww7 ww7Var = (ww7) this.d;
        int i2 = ww7Var.b + 1;
        int[] iArr = ww7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            ww7Var.a = iArr;
        }
        int i3 = ww7Var.b;
        iArr[i3] = i;
        ww7Var.b = i3 + 1;
        ((q28) this.b).a((m28) this.c, i);
        return this;
    }

    public final e4f c(int i) {
        if (((m28) this.c) == null) {
            return this;
        }
        e4f e4fVar = (e4f) this.e;
        if (e4fVar == null) {
            e4fVar = new e4f(q28.e(), (m28) this.c);
            this.e = e4fVar;
        }
        e4fVar.b(i);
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

    @Override // xr9
    public final void f() {
        an.i3(new sr9((e) this.b, (Context) this.c, (bqd) this.d, (wz9) this.e, (byte) 2), 200L);
    }

    public final boolean g() {
        ChatActivityEnterView chatActivityEnterView = ((xse) this.e).b.a;
        return (chatActivityEnterView.S || cm3.B(chatActivityEnterView.I3)) ? false : true;
    }

    @Override // jd9
    public final Object get() {
        switch (this.a) {
            case 5:
                return new ur4((xq4) ((yo4) this.b).b, (rsa) ((id9) this.c).get(), (b23) ((yo4) this.d).b, (psa) ((id9) this.e).get());
            default:
                return new jqa((Executor) ((jd9) this.b).get(), (x8a) ((jd9) this.c).get(), (s63) ((sg8) this.d).get(), (x8a) ((jd9) this.e).get(), false, (byte) 21);
        }
    }

    public final eo0 h(mse mseVar) {
        eo0 eo0Var;
        wn0 wn0Var;
        ChatActivityEnterView chatActivityEnterView = ((xse) this.e).b.a;
        float f2 = ChatActivityEnterView.s9;
        vd2 I0 = chatActivityEnterView.I0();
        go0 go0Var = chatActivityEnterView.N1;
        if (go0Var == null || I0 == null || (eo0Var = I0.r) == null || (wn0Var = eo0Var.w) == null) {
            return null;
        }
        return go0Var.c(mseVar, wn0Var, false);
    }

    public final void i(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.d;
        canvas.clipRect(0, 0, i, an.M(14.66f));
        RectF rectF = an.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, an.M(14.66f));
        canvas.saveLayerAlpha(rectF, q28.d4, 31);
        if (oo6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int M = i - an.M(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            vl3 vl3Var = (vl3) arrayList.get(i2);
            M = g09.C(4.0f, vl3Var.g, M);
            if (M < 0) {
                break;
            }
            if (oo6.a0) {
                canvas.translate(-vl3Var.g, 0.0f);
                vl3Var.a(canvas);
                canvas.translate(-an.M(4.0f), 0.0f);
            } else {
                vl3Var.a(canvas);
                canvas.translate(an.M(4.0f) + vl3Var.g, 0.0f);
            }
            i2++;
        }
        if (i2 < arrayList.size()) {
            int size = arrayList.size() - i2;
            vl3 vl3Var2 = (vl3) this.e;
            if (vl3Var2 == null || vl3Var2.a != size) {
                ul3 ul3Var = (ul3) this.b;
                vl3 vl3Var3 = new vl3();
                vl3Var3.a = size;
                vmd vmdVar = new vmd(uwb.i(size, "+"), 10.0f, an.o());
                vmdVar.q(ul3Var);
                vl3Var3.c = vmdVar;
                int M2 = an.M(9.32f);
                vmd vmdVar2 = vl3Var3.c;
                vl3Var3.g = M2 + ((int) vmdVar2.c);
                vmdVar2.h();
                int i3 = fqd.h8;
                vl3Var3.f = i3;
                vl3Var3.e = true;
                vl3Var3.d = fqd.v0(null, i3, false);
                this.e = vl3Var3;
                vl3Var2 = vl3Var3;
            }
            if (oo6.a0) {
                canvas.translate(-vl3Var2.g, 0.0f);
                ((vl3) this.e).a(canvas);
                canvas.translate(-an.M(4.0f), 0.0f);
            } else {
                vl3Var2.a(canvas);
                canvas.translate(an.M(4.0f) + ((vl3) this.e).g, 0.0f);
            }
        }
        canvas.restore();
    }

    @Override // xr9
    public final void j() {
        an.i3(new eg9((e) this.b, (wz9) this.e, (byte) 17), 200L);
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
            lk4.g(e, true);
        }
        return TextUtils.join("", arrayList);
    }

    public final void l(d4f d4fVar) {
        if (((d4f) this.c) != d4fVar) {
            return;
        }
        b4f b4fVar = (b4f) this.d;
        if (b4fVar != null) {
            an.r(b4fVar);
            this.d = null;
        }
        b4f b4fVar2 = (b4f) this.e;
        if (b4fVar2 != null) {
            an.r(b4fVar2);
            this.e = null;
        }
        synchronized (i4f.y) {
            i4f i4fVar = i4f.A;
            if (i4fVar != null) {
                i4fVar.q();
                i4f.A = null;
            }
        }
        this.c = null;
        d4fVar.c.run(-1L);
        L();
    }

    @Override // xr9
    public final void m() {
        e eVar = (e) this.b;
        eVar.showDialog(new w09(eVar, 3, true));
    }

    public final kyb n(i9 i9Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            kyb kybVar = (kyb) arrayList.get(i);
            if (kybVar != null && kybVar.b == i9Var) {
                return kybVar;
            }
        }
        kyb kybVar2 = new kyb((Context) this.c, i9Var);
        arrayList.add(kybVar2);
        return kybVar2;
    }

    public final float o() {
        n7 n7Var = ((xse) this.e).e0;
        if (n7Var == null) {
            return -1.0f;
        }
        if (n7Var.getLayout() != null) {
            return n7Var.getLayout().getHeight();
        }
        return 0.0f;
    }

    @Override // nxb
    public final /* synthetic */ dxb p(int i, int i2, byte[] bArr) {
        return uwb.d(this, bArr, i2);
    }

    public final boolean q(RectF rectF, boolean z) {
        char c;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        xse xseVar = (xse) this.e;
        if (xseVar.R != null) {
            ChatActivityEnterView chatActivityEnterView = xseVar.b.a;
            c5b c5bVar = chatActivityEnterView.e2;
            RectF rectF2 = chatActivityEnterView.J4;
            if (c5bVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr3);
                c5bVar.getLocationInWindow(iArr4);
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
                xseVar.R.getLocationInWindow(iArr2);
                ((ViewGroup) this.d).getLocationInWindow(iArr);
                rectF.offset(iArr[c] - iArr2[c], iArr[1] - iArr2[1]);
                return true;
            }
        }
        return false;
    }

    public final float r() {
        qx1 qx1Var = ((xse) this.e).b.a.H3;
        if (qx1Var == null) {
            return 0.0f;
        }
        if (qx1Var.a9 != null) {
            return qx1Var.k9 * 0.2f;
        }
        return qx1Var.g9 * (qx1Var.i9 != null ? qx1Var.j9 : 1.0f);
    }

    public final float s() {
        o02 o02Var = ((xse) this.e).b.a.I0;
        return o02Var != null ? o02Var.getTextSize() : an.M(18.0f);
    }

    public final boolean t() {
        qx1 qx1Var = ((xse) this.e).b.a.H3;
        return qx1Var == null || !qx1Var.B();
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                return ((yo4) this.e).toString();
            default:
                return super.toString();
        }
    }

    @Override // nxb
    public final void u(byte[] bArr, int i, int i2, mxb mxbVar, ey2 ey2Var) {
        e93 e93Var;
        int i3;
        int i4;
        int i5;
        int D;
        vm8 vm8Var = (vm8) this.d;
        int[] iArr = vm8Var.b;
        td8 td8Var = vm8Var.a;
        td8 td8Var2 = (td8) this.c;
        td8 td8Var3 = (td8) this.b;
        td8Var3.L(i + i2, bArr);
        td8Var3.N(i);
        Inflater inflater = (Inflater) this.e;
        if (inflater == null) {
            inflater = new Inflater();
            this.e = inflater;
        }
        if (ufe.V(td8Var3, td8Var2, inflater)) {
            td8Var3.L(td8Var2.c, td8Var2.a);
        }
        int i6 = 0;
        vm8Var.d = 0;
        vm8Var.e = 0;
        vm8Var.f = 0;
        vm8Var.g = 0;
        vm8Var.h = 0;
        vm8Var.i = 0;
        td8Var.K(0);
        vm8Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (td8Var3.a() >= 3) {
            int i7 = td8Var3.c;
            int A = td8Var3.A();
            int H = td8Var3.H();
            int i8 = td8Var3.b + H;
            if (i8 > i7) {
                td8Var3.N(i7);
                i3 = i6;
                e93Var = null;
            } else {
                char c = 128;
                if (A != 128) {
                    switch (A) {
                        case 20:
                            if (H % 5 == 2) {
                                td8Var3.O(2);
                                Arrays.fill(iArr, i6);
                                int i9 = H / 5;
                                int i10 = i6;
                                while (i10 < i9) {
                                    int A2 = td8Var3.A();
                                    char c2 = c;
                                    double A3 = td8Var3.A();
                                    double A4 = td8Var3.A() - 128;
                                    double A5 = td8Var3.A() - 128;
                                    iArr[A2] = (td8Var3.A() << 24) | (ufe.j((int) ((1.402d * A4) + A3), 0, q28.d4) << 16) | (ufe.j((int) ((A3 - (0.34414d * A5)) - (A4 * 0.71414d)), 0, q28.d4) << 8) | ufe.j((int) ((A5 * 1.772d) + A3), 0, q28.d4);
                                    i10++;
                                    c = c2;
                                    vm8Var = vm8Var;
                                }
                                vm8Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                td8Var3.O(3);
                                int i11 = H - 4;
                                if (((td8Var3.A() & 128) != 0 ? 1 : i6) != 0) {
                                    if (i11 >= 7 && (D = td8Var3.D()) >= 4) {
                                        vm8Var.h = td8Var3.H();
                                        vm8Var.i = td8Var3.H();
                                        td8Var.K(D - 4);
                                        i11 = H - 11;
                                    }
                                }
                                int i12 = td8Var.b;
                                int i13 = td8Var.c;
                                if (i12 < i13 && i11 > 0) {
                                    int min = Math.min(i11, i13 - i12);
                                    td8Var3.k(i12, min, td8Var.a);
                                    td8Var.N(i12 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                vm8Var.d = td8Var3.H();
                                vm8Var.e = td8Var3.H();
                                td8Var3.O(11);
                                vm8Var.f = td8Var3.H();
                                vm8Var.g = td8Var3.H();
                                break;
                            }
                            break;
                    }
                    e93Var = null;
                    i3 = 0;
                } else {
                    if (vm8Var.d == 0 || vm8Var.e == 0 || vm8Var.h == 0 || vm8Var.i == 0 || (i4 = td8Var.c) == 0 || td8Var.b != i4 || !vm8Var.c) {
                        e93Var = null;
                    } else {
                        td8Var.N(0);
                        int i14 = vm8Var.h * vm8Var.i;
                        int[] iArr2 = new int[i14];
                        int i15 = 0;
                        while (i15 < i14) {
                            int A6 = td8Var.A();
                            if (A6 != 0) {
                                i5 = i15 + 1;
                                iArr2[i15] = iArr[A6];
                            } else {
                                int A7 = td8Var.A();
                                if (A7 != 0) {
                                    i5 = ((A7 & 64) == 0 ? A7 & 63 : ((A7 & 63) << 8) | td8Var.A()) + i15;
                                    Arrays.fill(iArr2, i15, i5, (A7 & 128) == 0 ? iArr[0] : iArr[td8Var.A()]);
                                }
                            }
                            i15 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, vm8Var.h, vm8Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = vm8Var.f;
                        float f3 = vm8Var.d;
                        float f4 = f2 / f3;
                        float f5 = vm8Var.g;
                        float f6 = vm8Var.e;
                        e93Var = new e93(null, null, null, createBitmap, f5 / f6, 0, 0, f4, 0, TLObject.FLAG_31, -3.4028235E38f, vm8Var.h / f3, vm8Var.i / f6, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                    }
                    i3 = 0;
                    vm8Var.d = 0;
                    vm8Var.e = 0;
                    vm8Var.f = 0;
                    vm8Var.g = 0;
                    vm8Var.h = 0;
                    vm8Var.i = 0;
                    td8Var.K(0);
                    vm8Var.c = false;
                }
                td8Var3.N(i8);
            }
            if (e93Var != null) {
                arrayList.add(e93Var);
            }
            i6 = i3;
        }
        ey2Var.accept(new h93(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    public final boolean v() {
        return DictationAsr.a0() && DictationAsr.c0().length > 0;
    }

    @Override // nxb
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
                    r5e r5eVar = (r5e) arrayList.get(i2);
                    if (r5eVar.b == r5eVar.a.size()) {
                    }
                }
                return true;
            }
            if (((r5e) arrayList.get(i)).b == -1) {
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
            Matcher matcher = a4f.D0.matcher(trim);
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
                        p4h.c(trim).toString();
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
                                    throw new Exception(cz6.o("Premature left-side return of ", str5, " in ", trim));
                                }
                                z(matcher9.group(2), hashMap, zArr, i5);
                                if (zArr[0]) {
                                    throw new Exception(cz6.o("Premature right-side return of ", str5, " in ", trim));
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
        Matcher matcher = a4f.B0.matcher(trim);
        if (matcher.find()) {
            trim = trim.substring(matcher.group(0).length());
        } else {
            Matcher matcher2 = a4f.C0.matcher(trim);
            if (matcher2.find()) {
                trim = trim.substring(matcher2.group(0).length());
                zArr[0] = true;
            }
        }
        y(i, trim, hashMap);
    }

    @Override // nxb
    public final void reset() {
    }

    public /* synthetic */ e4f(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ e4f(byte b, boolean z) {
        this.a = b;
    }

    public e4f(iq2 iq2Var) {
        this.a = (byte) 12;
        ArrayList arrayList = (ArrayList) iq2Var.d;
        LinkedHashSet linkedHashSet = (LinkedHashSet) iq2Var.e;
        LinkedHashSet linkedHashSet2 = bw3.p;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList2.add(bw3.q.get((Class) it.next()));
        }
        this.b = arrayList2;
        y16 y16Var = (ts4) iq2Var.f;
        y16Var = y16Var == null ? new gph((byte) 23) : y16Var;
        this.d = y16Var;
        this.e = (ArrayList) iq2Var.c;
        ArrayList arrayList3 = (ArrayList) iq2Var.b;
        this.c = arrayList3;
        y16Var.y(new si4(arrayList3, Collections.EMPTY_MAP, (byte) 8));
    }

    public e4f(ul3 ul3Var) {
        this.a = (byte) 4;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = null;
        this.b = ul3Var;
    }

    public e4f(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.d = new ArrayList();
                this.e = new ArrayList();
                break;
            case 13:
                this.b = new td8();
                this.c = new td8();
                this.d = new vm8();
                break;
            default:
                this.b = new ArrayDeque();
                break;
        }
    }

    public e4f(Typeface typeface, ct7 ct7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.a = (byte) 10;
        this.e = typeface;
        this.b = ct7Var;
        this.d = new et7(1024);
        int a = ct7Var.a(6);
        if (a != 0) {
            int i5 = a + ct7Var.a;
            i = ct7Var.b.getInt(ct7Var.b.getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.c = new char[i << 1];
        int a2 = ct7Var.a(6);
        if (a2 != 0) {
            int i6 = a2 + ct7Var.a;
            i2 = ct7Var.b.getInt(ct7Var.b.getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            n44 n44Var = new n44(this, i7);
            bt7 b = n44Var.b();
            int a3 = b.a(4);
            Character.toChars(a3 != 0 ? b.b.getInt(a3 + b.a) : 0, (char[]) this.c, i7 << 1);
            bt7 b2 = n44Var.b();
            int a4 = b2.a(16);
            if (a4 != 0) {
                int i8 = a4 + b2.a;
                i3 = b2.b.getInt(b2.b.getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            if (i3 > 0) {
                et7 et7Var = (et7) this.d;
                bt7 b3 = n44Var.b();
                int a5 = b3.a(16);
                if (a5 != 0) {
                    int i9 = a5 + b3.a;
                    i4 = b3.b.getInt(b3.b.getInt(i9) + i9);
                } else {
                    i4 = 0;
                }
                et7Var.a(n44Var, 0, i4 - 1);
            } else {
                no6.j("invalid metadata codepoint length");
                throw null;
            }
        }
    }

    public e4f(yo4 yo4Var, Object obj, Object obj2, Object[] objArr) {
        this.a = (byte) 7;
        this.e = yo4Var;
        this.b = obj;
        this.c = obj2;
        this.d = objArr;
    }

    public e4f(Context context) {
        this.a = (byte) 2;
        this.b = context != null ? context.getApplicationContext() : null;
        this.d = jgg.a;
        if (context == null) {
            this.e = f20.f;
        }
    }

    public e4f(Context context, ActionMode.Callback callback) {
        this.a = (byte) 17;
        this.c = context;
        this.b = callback;
        this.d = new ArrayList();
        this.e = new y3b(0);
    }

    public e4f(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = new SparseBooleanArray();
        this.c = new pu(0);
        int size = arrayList.size();
        int i = TLObject.FLAG_31;
        kd8 kd8Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            kd8 kd8Var2 = (kd8) arrayList.get(i2);
            int i3 = kd8Var2.e;
            if (i3 > i) {
                kd8Var = kd8Var2;
                i = i3;
            }
        }
        this.e = kd8Var;
    }

    public e4f(String str) {
        this.a = (byte) 20;
        this.b = new ArrayList();
        this.d = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
        this.e = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
        this.c = str;
    }

    public e4f(xse xseVar, ViewGroup viewGroup) {
        this.a = (byte) 19;
        this.e = xseVar;
        this.d = viewGroup;
        this.b = new int[2];
        this.c = new int[2];
    }

    public e4f(q28 q28Var, m28 m28Var) {
        this.a = (byte) 11;
        ww7 ww7Var = new ww7();
        ww7Var.a = new int[16];
        this.d = ww7Var;
        this.b = q28Var;
        this.c = m28Var;
    }

    public e4f(uv2 uv2Var) {
        this.a = (byte) 18;
        this.b = new ArrayList();
        for (int i = 0; i < uv2Var.b.size(); i++) {
            ((ArrayList) this.b).add(new r5e());
        }
        this.c = new SparseArray();
        this.d = new SparseBooleanArray();
        this.e = new SparseIntArray();
    }

    public e4f(j4e j4eVar, boolean[] zArr) {
        this.a = (byte) 14;
        this.b = j4eVar;
        this.c = zArr;
        int i = j4eVar.a;
        this.d = new boolean[i];
        this.e = new boolean[i];
    }
}
