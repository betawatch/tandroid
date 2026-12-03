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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class fb extends FrameLayout {
    public final db E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public float K;
    public boolean L;
    public tt M;
    public ht N;
    public ht O;
    public AsyncTask P;
    public final qo5 a;
    public boolean b;
    public final fg0 c;
    public final FrameLayout d;
    public final FrameLayout e;
    public final ImageView f;
    public final fg0 h;
    public final ImageView n;
    public final TextView r;
    public final TextView s;
    public final i82 w;
    public final wa x;
    public final ArrayList y;

    public fb(Activity activity) {
        super(activity);
        int i = ygc.t0;
        this.y = new ArrayList();
        this.K = 0.0f;
        setWillNotDraw(false);
        int i2 = ygc.t0;
        c cVar = new c(this, (byte) 5);
        ua uaVar = new ua(this);
        qo5 qo5Var = new qo5((stb) null);
        this.a = qo5Var;
        wa waVar = new wa(this, activity, i2, cVar, uaVar, qo5Var);
        this.x = waVar;
        waVar.g3.r = false;
        waVar.setOverScrollMode(2);
        waVar.setPadding(0, 0, 0, 0);
        addView(waVar, sye.e(-1, -1, es7.D1));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.e = frameLayout2;
        fg0 Z = wtb.Z(this.H, this.J, 15, 15);
        this.c = Z;
        frameLayout2.setBackground(Z);
        d5f.b(frameLayout2, 0.04f, 1.25f);
        frameLayout.addView(frameLayout2, sye.d(-1, -2.0f, 7, 12.0f, 0.0f, 12.0f, 15.0f));
        ImageView imageView = new ImageView(activity);
        this.f = imageView;
        frameLayout2.addView(imageView, sye.d(24, 24.0f, 19, 16.0f, 16.0f, 16.0f, 16.0f));
        ImageView imageView2 = new ImageView(activity);
        this.n = imageView2;
        d5f.a(imageView2);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.msg_copy);
        fg0 Z2 = wtb.Z(0, 0, 6, 6);
        this.h = Z2;
        imageView2.setBackground(Z2);
        frameLayout2.addView(imageView2, sye.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        frameLayout2.addView(linearLayout, sye.d(-1, -2.0f, 16, 54.0f, 9.0f, 54.0f, 9.0f));
        TextView textView = new TextView(activity);
        this.r = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(pl.o());
        textView.setMaxLines(4);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView, sye.t(-1, -2, 55, 0, 0, 0, 2));
        TextView textView2 = new TextView(activity);
        this.s = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setMaxLines(3);
        textView2.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        linearLayout.addView(textView2, sye.t(-1, -2, 55, 0, 0, 0, 0));
        this.E = new db(null, i, new c1(this, (byte) 6));
        this.w = new i82(activity, (byte) 1);
        int i3 = wtb.Gl;
        c(wtb.w0(null, i3, false), pl.B(wtb.w0(null, i3, false)) >= 0.721f ? -16777216 : -1);
        setOpenProgress(0.0f);
        setImportantForAccessibility(4);
    }

    public static String a(u87 u87Var) {
        TLRPC.Message message = u87Var.k;
        if (message != null) {
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                return messageMedia.webpage.url;
            }
        }
        CharSequence charSequence = u87Var.v;
        if (charSequence == null || charSequence.length() <= 0) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(u87Var.v);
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
        eb ebVar = null;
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
                        eb ebVar2 = new eb(jSONObject.optString("name"), jSONObject.optLong("usage", System.currentTimeMillis()));
                        ebVar2.c = jSONObject.optDouble("rank", 0.0d);
                        arrayList.add(ebVar2);
                        i3++;
                        sharedPreferences2 = sharedPreferences;
                    } catch (Exception e) {
                        e = e;
                        ve4.g(e, true);
                        i = 0;
                        while (true) {
                            try {
                                if (i < arrayList.size()) {
                                }
                                i++;
                            } catch (Exception e2) {
                                ve4.g(e2, true);
                                return;
                            }
                        }
                        long currentTimeMillis = System.currentTimeMillis();
                        if (ebVar == null) {
                        }
                        ebVar.b = currentTimeMillis;
                        JSONArray jSONArray2 = new JSONArray();
                        while (i2 < Math.min(arrayList.size(), 20)) {
                        }
                        sharedPreferences.edit().putString("queries_json", jSONArray2.toString()).apply();
                    }
                }
                sharedPreferences = sharedPreferences2;
                Collections.sort(arrayList, new ta((byte) 1));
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
            eb ebVar3 = (eb) arrayList.get(i);
            if (TextUtils.equals(ebVar3.a, str)) {
                ebVar = ebVar3;
                break;
            }
            i++;
        }
        long currentTimeMillis2 = System.currentTimeMillis();
        if (ebVar == null) {
            ebVar.c += Math.exp((currentTimeMillis2 - ebVar.b) / 2419200.0d);
        } else {
            ebVar = new eb(str, currentTimeMillis2);
            arrayList.add(ebVar);
        }
        ebVar.b = currentTimeMillis2;
        JSONArray jSONArray22 = new JSONArray();
        for (i2 = 0; i2 < Math.min(arrayList.size(), 20); i2++) {
            eb ebVar4 = (eb) arrayList.get(i2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("name", ebVar4.a);
            jSONObject2.put("rank", ebVar4.c);
            jSONObject2.put("usage", ebVar4.b);
            jSONArray22.put(jSONObject2);
        }
        sharedPreferences.edit().putString("queries_json", jSONArray22.toString()).apply();
    }

    public final void c(int i, int i2) {
        if (this.F != i) {
            this.F = i;
            invalidate();
        }
        this.I = i2;
        float f = pl.B(i) >= 0.721f ? 0.0f : 1.0f;
        this.H = mo2.f(pl.T1(0.05f, 0.12f, f), i, i2);
        this.G = i;
        this.J = mo2.f(pl.T1(0.12f, 0.22f, f), i, i2);
        int i3 = this.H;
        fg0 fg0Var = this.c;
        wtb.F1(fg0Var, i3, false);
        wtb.F1(fg0Var, this.J, true);
        this.e.invalidate();
        this.r.setTextColor(i2);
        this.s.setTextColor(wtb.p1(0.6f, i2));
        ImageView imageView = this.f;
        if (imageView.getColorFilter() != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
        this.n.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        wtb.F1(this.h, wtb.p1(1.5f, this.J), true);
        int v = wtb.v(i, wtb.p1(0.05f, i2));
        int v2 = wtb.v(i, wtb.p1(0.55f, i2));
        qo5 qo5Var = this.a;
        SparseIntArray sparseIntArray = (SparseIntArray) qo5Var.b;
        SparseIntArray sparseIntArray2 = (SparseIntArray) qo5Var.b;
        sparseIntArray.put(wtb.d6, this.G);
        sparseIntArray2.put(wtb.G6, i2);
        sparseIntArray2.put(wtb.e7, v);
        sparseIntArray2.put(wtb.f7, v2);
        sparseIntArray2.put(wtb.G8, wtb.p1(0.2f, i2));
        sparseIntArray2.put(wtb.i6, wtb.p1(pl.T1(0.05f, 0.12f, f), i2));
        this.x.m1();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), getHeight() * this.K);
        canvas.drawColor(this.G);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.K < 0.3f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        db dbVar = this.E;
        if (dbVar == null || !this.L) {
            return;
        }
        dbVar.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        db dbVar = this.E;
        if (dbVar != null) {
            dbVar.c();
        }
    }

    public void setInput(String str) {
        AsyncTask asyncTask = this.P;
        String str2 = null;
        if (asyncTask != null) {
            asyncTask.cancel(true);
            this.P = null;
        }
        ArrayList arrayList = this.y;
        boolean z = !arrayList.isEmpty();
        byte b = 0;
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            wa waVar = this.x;
            waVar.g3.O(true);
            if (z != (!arrayList.isEmpty())) {
                waVar.f3.g1(0, 0);
                return;
            }
            return;
        }
        km5 km5Var = new km5(new sa(b, this, z));
        String str3 = m1a.a().c;
        if (str3 != null) {
            str2 = str3 + URLEncoder.encode(str);
        }
        this.P = km5Var.execute(str2);
    }

    public void setOpenProgress(float f) {
        if (Math.abs(this.K - f) > 1.0E-4f) {
            this.K = f;
            int i = f <= 1.0E-4f ? 4 : 0;
            if (getImportantForAccessibility() != i) {
                setImportantForAccessibility(i);
            }
            invalidate();
        }
    }

    public void setOpened(boolean z) {
        db dbVar = this.E;
        boolean z2 = z && dbVar != null;
        this.L = z2;
        if (z2) {
            dbVar.a();
        }
    }
}
