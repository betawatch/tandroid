// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.AsyncTask;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ib extends FrameLayout {
    public final gb H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public float N;
    public boolean O;
    public sd P;
    public wt Q;
    public wt R;
    public AsyncTask S;
    public final yv5 a;
    public boolean b;
    public final w2a c;
    public final FrameLayout d;
    public final FrameLayout e;
    public final ImageView f;
    public final w2a h;
    public final ImageView n;
    public final TextView r;
    public final TextView s;
    public final q92 w;
    public final za x;
    public final ArrayList y;

    public ib(Activity activity) {
        super(activity);
        int i = ztc.w0;
        this.y = new ArrayList();
        this.N = 0.0f;
        setWillNotDraw(false);
        int i2 = ztc.w0;
        c cVar = new c(this, (byte) 5);
        xa xaVar = new xa(this);
        yv5 yv5Var = new yv5((f6c) null);
        this.a = yv5Var;
        za zaVar = new za(this, activity, i2, cVar, xaVar, yv5Var);
        this.x = zaVar;
        zaVar.k3.r = false;
        zaVar.setOverScrollMode(2);
        zaVar.setPadding(0, 0, 0, 0);
        addView(zaVar, zdf.e(-1, -1, v18.D1));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.e = frameLayout2;
        w2a W = j6c.W(this.K, this.M, 15, 15);
        this.c = W;
        frameLayout2.setBackground(W);
        nkf.b(frameLayout2, 0.04f, 1.25f);
        frameLayout.addView(frameLayout2, zdf.d(-1, -2.0f, 7, 12.0f, 0.0f, 12.0f, 15.0f));
        ImageView imageView = new ImageView(activity);
        this.f = imageView;
        frameLayout2.addView(imageView, zdf.d(24, 24.0f, 19, 16.0f, 16.0f, 16.0f, 16.0f));
        ImageView imageView2 = new ImageView(activity);
        this.n = imageView2;
        nkf.a(imageView2);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.msg_copy);
        w2a W2 = j6c.W(0, 0, 6, 6);
        this.h = W2;
        imageView2.setBackground(W2);
        frameLayout2.addView(imageView2, zdf.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        frameLayout2.addView(linearLayout, zdf.d(-1, -2.0f, 16, 54.0f, 9.0f, 54.0f, 9.0f));
        TextView textView = new TextView(activity);
        this.r = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(cm.o());
        textView.setMaxLines(4);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView, zdf.t(-1, -2, 55, 0, 0, 0, 2));
        TextView textView2 = new TextView(activity);
        this.s = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setMaxLines(3);
        textView2.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        linearLayout.addView(textView2, zdf.t(-1, -2, 55, 0, 0, 0, 0));
        this.H = new gb(null, i, new b1(this, (byte) 6));
        this.w = new q92(activity, (byte) 1);
        int i3 = j6c.yl;
        c(j6c.v0(null, i3, false), cm.B(j6c.v0(null, i3, false)) >= 0.721f ? -16777216 : -1);
        setOpenProgress(0.0f);
        setImportantForAccessibility(4);
    }

    public static String a(ug7 ug7Var) {
        TLRPC.Message message = ug7Var.k;
        if (message != null) {
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                return messageMedia.webpage.url;
            }
        }
        CharSequence charSequence = ug7Var.v;
        if (charSequence == null || charSequence.length() <= 0) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ug7Var.v);
        for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
            String url = uRLSpan.getURL();
            if (url != null && !url.startsWith("@") && !url.startsWith("#") && !url.startsWith("$")) {
                return url;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0082 A[Catch: Exception -> 0x00e3, TryCatch #2 {Exception -> 0x00e3, blocks: (B:6:0x0063, B:8:0x0069, B:10:0x0079, B:13:0x007c, B:15:0x0082, B:16:0x009f, B:17:0x00a7, B:19:0x00b3, B:21:0x00d3, B:25:0x0097), top: B:5:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b3 A[Catch: Exception -> 0x00e3, LOOP:1: B:17:0x00a7->B:19:0x00b3, LOOP_END, TryCatch #2 {Exception -> 0x00e3, blocks: (B:6:0x0063, B:8:0x0069, B:10:0x0079, B:13:0x007c, B:15:0x0082, B:16:0x009f, B:17:0x00a7, B:19:0x00b3, B:21:0x00d3, B:25:0x0097), top: B:5:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0097 A[Catch: Exception -> 0x00e3, TryCatch #2 {Exception -> 0x00e3, blocks: (B:6:0x0063, B:8:0x0069, B:10:0x0079, B:13:0x007c, B:15:0x0082, B:16:0x009f, B:17:0x00a7, B:19:0x00b3, B:21:0x00d3, B:25:0x0097), top: B:5:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007c A[EDGE_INSN: B:26:0x007c->B:13:0x007c BREAK  A[LOOP:0: B:5:0x0063->B:10:0x0079], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0069 A[Catch: Exception -> 0x00e3, TryCatch #2 {Exception -> 0x00e3, blocks: (B:6:0x0063, B:8:0x0069, B:10:0x0079, B:13:0x007c, B:15:0x0082, B:16:0x009f, B:17:0x00a7, B:19:0x00b3, B:21:0x00d3, B:25:0x0097), top: B:5:0x0063 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(Context context, String str) {
        SharedPreferences sharedPreferences;
        int i;
        int i2;
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("webhistory", 0);
        hb hbVar = null;
        String string = sharedPreferences2.getString("queries_json", null);
        ArrayList arrayList = new ArrayList();
        if (string != null) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                int i3 = 0;
                while (i3 < jSONArray.length()) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i3);
                    sharedPreferences = sharedPreferences2;
                    try {
                        hb hbVar2 = new hb(jSONObject.optString("name"), jSONObject.optLong("usage", System.currentTimeMillis()));
                        hbVar2.c = jSONObject.optDouble("rank", 0.0d);
                        arrayList.add(hbVar2);
                        i3++;
                        sharedPreferences2 = sharedPreferences;
                    } catch (Exception e) {
                        e = e;
                        pj4.g(e, true);
                        i = 0;
                        while (true) {
                            try {
                                if (i < arrayList.size()) {
                                }
                                i++;
                            } catch (Exception e2) {
                                pj4.g(e2, true);
                                return;
                            }
                        }
                        long currentTimeMillis = System.currentTimeMillis();
                        if (hbVar == null) {
                        }
                        hbVar.b = currentTimeMillis;
                        JSONArray jSONArray2 = new JSONArray();
                        while (i2 < Math.min(arrayList.size(), 20)) {
                        }
                        sharedPreferences.edit().putString("queries_json", jSONArray2.toString()).apply();
                    }
                }
                sharedPreferences = sharedPreferences2;
                Collections.sort(arrayList, new wa((byte) 1));
            } catch (Exception e3) {
                e = e3;
                sharedPreferences = sharedPreferences2;
            }
        } else {
            sharedPreferences = sharedPreferences2;
        }
        i = 0;
        while (true) {
            if (i < arrayList.size()) {
                break;
            }
            hb hbVar3 = (hb) arrayList.get(i);
            if (TextUtils.equals(hbVar3.a, str)) {
                hbVar = hbVar3;
                break;
            }
            i++;
        }
        long currentTimeMillis2 = System.currentTimeMillis();
        if (hbVar == null) {
            hbVar.c += Math.exp((currentTimeMillis2 - hbVar.b) / 2419200.0d);
        } else {
            hbVar = new hb(str, currentTimeMillis2);
            arrayList.add(hbVar);
        }
        hbVar.b = currentTimeMillis2;
        JSONArray jSONArray22 = new JSONArray();
        for (i2 = 0; i2 < Math.min(arrayList.size(), 20); i2++) {
            hb hbVar4 = (hb) arrayList.get(i2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("name", hbVar4.a);
            jSONObject2.put("rank", hbVar4.c);
            jSONObject2.put("usage", hbVar4.b);
            jSONArray22.put(jSONObject2);
        }
        sharedPreferences.edit().putString("queries_json", jSONArray22.toString()).apply();
    }

    public final void c(int i, int i2) {
        if (this.I != i) {
            this.I = i;
            invalidate();
        }
        this.L = i2;
        float f = cm.B(i) >= 0.721f ? 0.0f : 1.0f;
        this.K = lq2.f(cm.U1(0.05f, 0.12f, f), i, i2);
        this.J = i;
        this.M = lq2.f(cm.U1(0.12f, 0.22f, f), i, i2);
        int i3 = this.K;
        w2a w2aVar = this.c;
        j6c.F1(w2aVar, i3, false);
        j6c.F1(w2aVar, this.M, true);
        this.e.invalidate();
        this.r.setTextColor(i2);
        this.s.setTextColor(j6c.p1(0.6f, i2));
        ImageView imageView = this.f;
        if (imageView.getColorFilter() != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
        this.n.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        j6c.F1(this.h, j6c.p1(1.5f, this.M), true);
        int s = j6c.s(i, j6c.p1(0.05f, i2));
        int s2 = j6c.s(i, j6c.p1(0.55f, i2));
        yv5 yv5Var = this.a;
        SparseIntArray sparseIntArray = (SparseIntArray) yv5Var.b;
        SparseIntArray sparseIntArray2 = (SparseIntArray) yv5Var.b;
        sparseIntArray.put(j6c.X5, this.J);
        sparseIntArray2.put(j6c.A6, i2);
        sparseIntArray2.put(j6c.Y6, s);
        sparseIntArray2.put(j6c.Z6, s2);
        sparseIntArray2.put(j6c.A8, j6c.p1(0.2f, i2));
        sparseIntArray2.put(j6c.c6, j6c.p1(cm.U1(0.05f, 0.12f, f), i2));
        this.x.m1();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), getHeight() * this.N);
        canvas.drawColor(this.J);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.N < 0.3f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gb gbVar = this.H;
        if (gbVar == null || !this.O) {
            return;
        }
        gbVar.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gb gbVar = this.H;
        if (gbVar != null) {
            gbVar.c();
        }
    }

    public void setInput(String str) {
        AsyncTask asyncTask = this.S;
        String str2 = null;
        if (asyncTask != null) {
            asyncTask.cancel(true);
            this.S = null;
        }
        ArrayList arrayList = this.y;
        boolean z = !arrayList.isEmpty();
        byte b = 0;
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            za zaVar = this.x;
            zaVar.k3.O(true);
            if (z != (!arrayList.isEmpty())) {
                zaVar.j3.g1(0, 0);
                return;
            }
            return;
        }
        st5 st5Var = new st5(new va(b, this, z));
        String str3 = sca.a().c;
        if (str3 != null) {
            str2 = str3 + URLEncoder.encode(str);
        }
        this.S = st5Var.execute(str2);
    }

    public void setOpenProgress(float f) {
        if (Math.abs(this.N - f) > 1.0E-4f) {
            this.N = f;
            int i = f <= 1.0E-4f ? 4 : 0;
            if (getImportantForAccessibility() != i) {
                setImportantForAccessibility(i);
            }
            invalidate();
        }
    }

    public void setOpened(boolean z) {
        gb gbVar = this.H;
        boolean z2 = z && gbVar != null;
        this.O = z2;
        if (z2) {
            gbVar.a();
        }
    }
}
