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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
    public ho7 P;
    public uu Q;
    public uu R;
    public AsyncTask S;
    public final uw5 a;
    public boolean b;
    public final f3a c;
    public final FrameLayout d;
    public final FrameLayout e;
    public final ImageView f;
    public final f3a h;
    public final ImageView n;
    public final TextView r;
    public final TextView s;
    public final fa2 w;
    public final za x;
    public final ArrayList y;

    public ib(Activity activity) {
        super(activity);
        int i = aee.w0;
        this.y = new ArrayList();
        this.N = 0.0f;
        setWillNotDraw(false);
        int i2 = aee.w0;
        d dVar = new d(this, (byte) 5);
        xa xaVar = new xa(this);
        uw5 uw5Var = new uw5((bqd) null);
        this.a = uw5Var;
        za zaVar = new za(this, activity, i2, dVar, xaVar, uw5Var);
        this.x = zaVar;
        zaVar.j3.r = false;
        zaVar.setOverScrollMode(2);
        zaVar.setPadding(0, 0, 0, 0);
        addView(zaVar, hyg.e(-1, -1, q28.D1));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.e = frameLayout2;
        f3a X = fqd.X(this.K, this.M, 15, 15);
        this.c = X;
        frameLayout2.setBackground(X);
        y4h.b(frameLayout2, 0.04f, 1.25f);
        frameLayout.addView(frameLayout2, hyg.d(-1, -2.0f, 7, 12.0f, 0.0f, 12.0f, 15.0f));
        ImageView imageView = new ImageView(activity);
        this.f = imageView;
        frameLayout2.addView(imageView, hyg.d(24, 24.0f, 19, 16.0f, 16.0f, 16.0f, 16.0f));
        ImageView imageView2 = new ImageView(activity);
        this.n = imageView2;
        y4h.a(imageView2);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.msg_copy);
        f3a X2 = fqd.X(0, 0, 6, 6);
        this.h = X2;
        imageView2.setBackground(X2);
        frameLayout2.addView(imageView2, hyg.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        frameLayout2.addView(linearLayout, hyg.d(-1, -2.0f, 16, 54.0f, 9.0f, 54.0f, 9.0f));
        TextView textView = new TextView(activity);
        this.r = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(an.o());
        textView.setMaxLines(4);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView, hyg.t(-1, -2, 55, 0, 0, 0, 2));
        TextView textView2 = new TextView(activity);
        this.s = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setMaxLines(3);
        textView2.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        linearLayout.addView(textView2, hyg.t(-1, -2, 55, 0, 0, 0, 0));
        this.H = new gb(null, i, new b1(this, (byte) 6));
        this.w = new fa2(activity, (byte) 1);
        int i3 = fqd.yl;
        c(fqd.v0(null, i3, false), an.B(fqd.v0(null, i3, false)) >= 0.721f ? -16777216 : -1);
        setOpenProgress(0.0f);
        setImportantForAccessibility(4);
    }

    public static String a(hh7 hh7Var) {
        TLRPC.Message message = hh7Var.k;
        if (message != null) {
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                return messageMedia.webpage.url;
            }
        }
        CharSequence charSequence = hh7Var.v;
        if (charSequence == null || charSequence.length() <= 0) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hh7Var.v);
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
                        lk4.g(e, true);
                        i = 0;
                        while (true) {
                            try {
                                if (i < arrayList.size()) {
                                }
                                i++;
                            } catch (Exception e2) {
                                lk4.g(e2, true);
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
        float f = an.B(i) >= 0.721f ? 0.0f : 1.0f;
        this.K = fr2.f(an.V1(0.05f, 0.12f, f), i, i2);
        this.J = i;
        this.M = fr2.f(an.V1(0.12f, 0.22f, f), i, i2);
        int i3 = this.K;
        f3a f3aVar = this.c;
        fqd.G1(f3aVar, i3, false);
        fqd.G1(f3aVar, this.M, true);
        this.e.invalidate();
        this.r.setTextColor(i2);
        this.s.setTextColor(fqd.q1(0.6f, i2));
        ImageView imageView = this.f;
        if (imageView.getColorFilter() != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
        this.n.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        fqd.G1(this.h, fqd.q1(1.5f, this.M), true);
        int s = fqd.s(i, fqd.q1(0.05f, i2));
        int s2 = fqd.s(i, fqd.q1(0.55f, i2));
        uw5 uw5Var = this.a;
        SparseIntArray sparseIntArray = (SparseIntArray) uw5Var.b;
        SparseIntArray sparseIntArray2 = (SparseIntArray) uw5Var.b;
        sparseIntArray.put(fqd.X5, this.J);
        sparseIntArray2.put(fqd.A6, i2);
        sparseIntArray2.put(fqd.Y6, s);
        sparseIntArray2.put(fqd.Z6, s2);
        sparseIntArray2.put(fqd.A8, fqd.q1(0.2f, i2));
        sparseIntArray2.put(fqd.c6, fqd.q1(an.V1(0.05f, 0.12f, f), i2));
        this.x.n1();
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
            zaVar.j3.O(true);
            if (z != (!arrayList.isEmpty())) {
                zaVar.i3.g1(0, 0);
                return;
            }
            return;
        }
        ou5 ou5Var = new ou5(new va(b, this, z));
        String str3 = ada.a().c;
        if (str3 != null) {
            str2 = str3 + URLEncoder.encode(str);
        }
        this.S = ou5Var.execute(str2);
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
