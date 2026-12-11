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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hb extends FrameLayout {
    public final fb E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public float K;
    public boolean L;
    public qd M;
    public tt N;
    public tt O;
    public AsyncTask P;
    public final gq5 a;
    public boolean b;
    public final pg0 c;
    public final FrameLayout d;
    public final FrameLayout e;
    public final ImageView f;
    public final pg0 h;
    public final ImageView n;
    public final TextView r;
    public final TextView s;
    public final n82 w;
    public final ya x;
    public final ArrayList y;

    public hb(Activity activity) {
        super(activity);
        int i = djc.t0;
        this.y = new ArrayList();
        this.K = 0.0f;
        setWillNotDraw(false);
        int i2 = djc.t0;
        c cVar = new c(this, (byte) 5);
        wa waVar = new wa(this);
        gq5 gq5Var = new gq5((ewb) null);
        this.a = gq5Var;
        ya yaVar = new ya(this, activity, i2, cVar, waVar, gq5Var);
        this.x = yaVar;
        yaVar.h3.r = false;
        yaVar.setOverScrollMode(2);
        yaVar.setPadding(0, 0, 0, 0);
        addView(yaVar, b1f.e(-1, -1, ru7.D1));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.e = frameLayout2;
        pg0 Z = jwb.Z(this.H, this.J, 15, 15);
        this.c = Z;
        frameLayout2.setBackground(Z);
        n7f.b(frameLayout2, 0.04f, 1.25f);
        frameLayout.addView(frameLayout2, b1f.d(-1, -2.0f, 7, 12.0f, 0.0f, 12.0f, 15.0f));
        ImageView imageView = new ImageView(activity);
        this.f = imageView;
        frameLayout2.addView(imageView, b1f.d(24, 24.0f, 19, 16.0f, 16.0f, 16.0f, 16.0f));
        ImageView imageView2 = new ImageView(activity);
        this.n = imageView2;
        n7f.a(imageView2);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.msg_copy);
        pg0 Z2 = jwb.Z(0, 0, 6, 6);
        this.h = Z2;
        imageView2.setBackground(Z2);
        frameLayout2.addView(imageView2, b1f.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        frameLayout2.addView(linearLayout, b1f.d(-1, -2.0f, 16, 54.0f, 9.0f, 54.0f, 9.0f));
        TextView textView = new TextView(activity);
        this.r = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(am.o());
        textView.setMaxLines(4);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView, b1f.t(-1, -2, 55, 0, 0, 0, 2));
        TextView textView2 = new TextView(activity);
        this.s = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setMaxLines(3);
        textView2.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        linearLayout.addView(textView2, b1f.t(-1, -2, 55, 0, 0, 0, 0));
        this.E = new fb(null, i, new c1(this, (byte) 6));
        this.w = new n82(activity, (byte) 1);
        int i3 = jwb.El;
        c(jwb.x0(null, i3, false), am.B(jwb.x0(null, i3, false)) >= 0.721f ? -16777216 : -1);
        setOpenProgress(0.0f);
        setImportantForAccessibility(4);
    }

    public static String a(ca7 ca7Var) {
        TLRPC.Message message = ca7Var.k;
        if (message != null) {
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                return messageMedia.webpage.url;
            }
        }
        CharSequence charSequence = ca7Var.v;
        if (charSequence == null || charSequence.length() <= 0) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ca7Var.v);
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
        gb gbVar = null;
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
                        gb gbVar2 = new gb(jSONObject.optString("name"), jSONObject.optLong("usage", System.currentTimeMillis()));
                        gbVar2.c = jSONObject.optDouble("rank", 0.0d);
                        arrayList.add(gbVar2);
                        i3++;
                        sharedPreferences2 = sharedPreferences;
                    } catch (Exception e) {
                        e = e;
                        lf4.g(e, true);
                        i = 0;
                        while (true) {
                            try {
                                if (i < arrayList.size()) {
                                }
                                i++;
                            } catch (Exception e2) {
                                lf4.g(e2, true);
                                return;
                            }
                        }
                        long currentTimeMillis = System.currentTimeMillis();
                        if (gbVar == null) {
                        }
                        gbVar.b = currentTimeMillis;
                        JSONArray jSONArray2 = new JSONArray();
                        while (i2 < Math.min(arrayList.size(), 20)) {
                        }
                        sharedPreferences.edit().putString("queries_json", jSONArray2.toString()).apply();
                    }
                }
                sharedPreferences = sharedPreferences2;
                Collections.sort(arrayList, new va((byte) 1));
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
            gb gbVar3 = (gb) arrayList.get(i);
            if (TextUtils.equals(gbVar3.a, str)) {
                gbVar = gbVar3;
                break;
            }
            i++;
        }
        long currentTimeMillis2 = System.currentTimeMillis();
        if (gbVar == null) {
            gbVar.c += Math.exp((currentTimeMillis2 - gbVar.b) / 2419200.0d);
        } else {
            gbVar = new gb(str, currentTimeMillis2);
            arrayList.add(gbVar);
        }
        gbVar.b = currentTimeMillis2;
        JSONArray jSONArray22 = new JSONArray();
        for (i2 = 0; i2 < Math.min(arrayList.size(), 20); i2++) {
            gb gbVar4 = (gb) arrayList.get(i2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("name", gbVar4.a);
            jSONObject2.put("rank", gbVar4.c);
            jSONObject2.put("usage", gbVar4.b);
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
        float f = am.B(i) >= 0.721f ? 0.0f : 1.0f;
        this.H = vo2.f(am.U1(0.05f, 0.12f, f), i, i2);
        this.G = i;
        this.J = vo2.f(am.U1(0.12f, 0.22f, f), i, i2);
        int i3 = this.H;
        pg0 pg0Var = this.c;
        jwb.H1(pg0Var, i3, false);
        jwb.H1(pg0Var, this.J, true);
        this.e.invalidate();
        this.r.setTextColor(i2);
        this.s.setTextColor(jwb.r1(0.6f, i2));
        ImageView imageView = this.f;
        if (imageView.getColorFilter() != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
        this.n.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        jwb.H1(this.h, jwb.r1(1.5f, this.J), true);
        int v = jwb.v(i, jwb.r1(0.05f, i2));
        int v2 = jwb.v(i, jwb.r1(0.55f, i2));
        gq5 gq5Var = this.a;
        SparseIntArray sparseIntArray = (SparseIntArray) gq5Var.b;
        SparseIntArray sparseIntArray2 = (SparseIntArray) gq5Var.b;
        sparseIntArray.put(jwb.d6, this.G);
        sparseIntArray2.put(jwb.G6, i2);
        sparseIntArray2.put(jwb.e7, v);
        sparseIntArray2.put(jwb.f7, v2);
        sparseIntArray2.put(jwb.G8, jwb.r1(0.2f, i2));
        sparseIntArray2.put(jwb.i6, jwb.r1(am.U1(0.05f, 0.12f, f), i2));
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
        fb fbVar = this.E;
        if (fbVar == null || !this.L) {
            return;
        }
        fbVar.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        fb fbVar = this.E;
        if (fbVar != null) {
            fbVar.c();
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
            ya yaVar = this.x;
            yaVar.h3.O(true);
            if (z != (!arrayList.isEmpty())) {
                yaVar.g3.g1(0, 0);
                return;
            }
            return;
        }
        ao5 ao5Var = new ao5(new ua(b, this, z));
        String str3 = q3a.a().c;
        if (str3 != null) {
            str2 = str3 + URLEncoder.encode(str);
        }
        this.P = ao5Var.execute(str2);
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
        fb fbVar = this.E;
        boolean z2 = z && fbVar != null;
        this.L = z2;
        if (z2) {
            fbVar.a();
        }
    }
}
