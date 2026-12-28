// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mha extends FrameLayout {
    public boolean a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public cg0 f;
    public cg0 h;
    public sd0 n;
    public boolean r;
    public sn s;
    public LinearLayout w;
    public int x;

    /* JADX WARN: Removed duplicated region for block: B:13:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static vo2 a(int i, aqb aqbVar) {
        String str;
        int i2;
        int i3;
        String lowerCase = aqbVar.platform.toLowerCase();
        if (lowerCase.isEmpty()) {
            lowerCase = aqbVar.system_version.toLowerCase();
        }
        String lowerCase2 = aqbVar.device_model.toLowerCase();
        boolean contains = lowerCase.contains("android");
        int i4 = R.drawable.device_web_other;
        if ((!contains && !lowerCase.contains("ios")) || ((str = aqbVar.app_name) != null && str.toLowerCase().contains("web"))) {
            if (lowerCase2.contains("safari")) {
                i2 = aje.O7;
                i3 = aje.V7;
                i4 = R.drawable.device_web_safari;
            } else if (lowerCase2.contains("edge")) {
                i2 = aje.O7;
                i3 = aje.V7;
                i4 = R.drawable.device_web_edge;
            } else if (lowerCase2.contains("chrome")) {
                i2 = aje.O7;
                i3 = aje.V7;
                i4 = R.drawable.device_web_chrome;
            } else if (lowerCase2.contains("opera")) {
                i2 = aje.O7;
                i3 = aje.V7;
                i4 = R.drawable.device_web_opera;
            } else if (lowerCase2.contains("firefox")) {
                i2 = aje.O7;
                i3 = aje.V7;
                i4 = R.drawable.device_web_firefox;
            } else if (lowerCase2.contains("vivaldi")) {
                i2 = aje.O7;
                i3 = aje.V7;
            }
            Drawable mutate = a.b.getDrawable(i4).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(aje.v0(null, aje.D7, false), PorterDuff.Mode.SRC_IN));
            float f = i;
            int M = nm.M(f);
            int v0 = i2 != -1 ? -16777216 : aje.v0(null, i2, false);
            int v02 = i3 != -1 ? aje.v0(null, i3, false) : -16777216;
            z9 z9Var = new z9((byte) 3);
            z9Var.b = M;
            Paint paint = new Paint(1);
            z9Var.c = paint;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, M, new int[]{v0, v02}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            vo2 vo2Var = new vo2(z9Var, mutate);
            if (lowerCase.contains("fragment")) {
                vo2Var.e = (int) ((mutate.getIntrinsicWidth() / 44.0f) * f);
                vo2Var.f = (int) ((mutate.getIntrinsicHeight() / 44.0f) * f);
            }
            return vo2Var;
        }
        if (lowerCase.contains("ios")) {
            i4 = lowerCase2.contains("ipad") ? R.drawable.device_tablet_ios : R.drawable.device_phone_ios;
            i2 = aje.N7;
            i3 = aje.U7;
        } else if (lowerCase.contains("windows")) {
            i2 = aje.M7;
            i3 = aje.T7;
            i4 = R.drawable.device_desktop_win;
        } else if (lowerCase.contains("macos")) {
            i2 = aje.M7;
            i3 = aje.T7;
            i4 = R.drawable.device_desktop_osx;
        } else if (lowerCase.contains("android")) {
            i4 = lowerCase2.contains("tab") ? R.drawable.device_tablet_android : R.drawable.device_phone_android;
            i2 = aje.L7;
            i3 = aje.S7;
        } else {
            if (lowerCase.contains("fragment")) {
                i4 = R.drawable.fragment;
            } else if (lowerCase.equalsIgnoreCase("search")) {
                i2 = aje.N7;
                i3 = aje.U7;
                i4 = R.drawable.msg_search;
            } else if (lowerCase.contains("anonymous")) {
                i2 = aje.N7;
                i3 = aje.U7;
                i4 = R.drawable.large_hidden;
            } else if (lowerCase.contains("premiumbot")) {
                i2 = aje.hk;
                i3 = aje.gk;
                i4 = R.drawable.filled_star_plus;
            } else if (lowerCase.contains("ads")) {
                i2 = aje.O7;
                i3 = aje.V7;
                i4 = R.drawable.msg_channel;
            } else if (lowerCase.contains("api")) {
                i2 = aje.L7;
                i3 = aje.S7;
                i4 = R.drawable.filled_paid_broadcast;
            } else if (lowerCase.equals("?")) {
                i4 = R.drawable.msg_emoji_question;
            } else if (aqbVar.app_name.toLowerCase().contains("desktop")) {
                i2 = aje.M7;
                i3 = aje.T7;
                i4 = R.drawable.device_desktop_other;
            } else {
                i2 = aje.O7;
                i3 = aje.V7;
            }
            i2 = -1;
            i3 = -1;
        }
        Drawable mutate2 = a.b.getDrawable(i4).mutate();
        mutate2.setColorFilter(new PorterDuffColorFilter(aje.v0(null, aje.D7, false), PorterDuff.Mode.SRC_IN));
        float f2 = i;
        int M2 = nm.M(f2);
        if (i2 != -1) {
        }
        if (i3 != -1) {
        }
        z9 z9Var2 = new z9((byte) 3);
        z9Var2.b = M2;
        Paint paint2 = new Paint(1);
        z9Var2.c = paint2;
        paint2.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, M2, new int[]{v0, v02}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        vo2 vo2Var2 = new vo2(z9Var2, mutate2);
        if (lowerCase.contains("fragment")) {
        }
        return vo2Var2;
    }

    public static vo2 b(int i, String str) {
        aqb aqbVar = new aqb();
        aqbVar.device_model = str;
        aqbVar.platform = str;
        aqbVar.app_name = str;
        return a(i, aqbVar);
    }

    private void setContentAlpha(float f) {
        TextView textView = this.e;
        if (textView != null) {
            textView.setAlpha(f);
        }
        TextView textView2 = this.d;
        if (textView2 != null) {
            textView2.setAlpha(f);
        }
        TextView textView3 = this.b;
        if (textView3 != null) {
            textView3.setAlpha(f);
        }
        TextView textView4 = this.c;
        if (textView4 != null) {
            textView4.setAlpha(f);
        }
        cg0 cg0Var = this.h;
        if (cg0Var != null) {
            cg0Var.setAlpha(f);
        }
        cg0 cg0Var2 = this.f;
        if (cg0Var2 != null) {
            cg0Var2.setAlpha(1.0f - f);
        }
        LinearLayout linearLayout = this.w;
        if (linearLayout != null) {
            linearLayout.setAlpha(f);
        }
    }

    public final void c(TLObject tLObject, boolean z) {
        String str;
        String e1;
        float f;
        TextView textView = this.c;
        TextView textView2 = this.e;
        TextView textView3 = this.d;
        TextView textView4 = this.b;
        int i = this.x;
        sd0 sd0Var = this.n;
        this.r = z;
        cg0 cg0Var = this.h;
        cg0Var.setRoundRadius(nm.M(10.0f));
        if (tLObject instanceof pxb) {
            pxb pxbVar = (pxb) tLObject;
            qzc b2 = gj7.w1(i).b2(Long.valueOf(pxbVar.bot_id));
            sd0Var.p(b2);
            cg0Var.setRoundRadius(nm.M(21.0f));
            cg0Var.g(b2, sd0Var);
            textView4.setText(n6f.r(b2));
            textView3.setText(ki6.M0(2131745116, null));
            if (TLObject.hasFlag(pxbVar.flags, 2)) {
                textView2.setText(ki6.a0(null, null, 2131745114, ki6.x(pxbVar.date, false)));
                return;
            }
            return;
        }
        if (!(tLObject instanceof aqb)) {
            if (tLObject instanceof e2d) {
                e2d e2dVar = (e2d) tLObject;
                qzc b22 = gj7.w1(i).b2(Long.valueOf(e2dVar.bot_id));
                textView4.setText(e2dVar.domain);
                if (b22 != null) {
                    sd0Var.p(b22);
                    str = n6f.k(b22, true);
                    cg0Var.g(b22, sd0Var);
                } else {
                    str = "";
                }
                int i2 = aje.u6;
                setTag(Integer.valueOf(i2));
                textView.setText(ki6.e1(e2dVar.date_active));
                cke.X(textView, i2, null);
                StringBuilder sb = new StringBuilder();
                if (e2dVar.ip.length() != 0) {
                    sb.append(e2dVar.ip);
                }
                if (e2dVar.region.length() != 0) {
                    if (sb.length() != 0) {
                        sb.append(" ");
                    }
                    sb.append("— ");
                    sb.append(e2dVar.region);
                }
                textView2.setText(sb);
                StringBuilder sb2 = new StringBuilder();
                if (!TextUtils.isEmpty(str)) {
                    sb2.append(str);
                }
                if (e2dVar.browser.length() != 0) {
                    if (sb2.length() != 0) {
                        sb2.append(", ");
                    }
                    sb2.append(e2dVar.browser);
                }
                if (e2dVar.platform.length() != 0) {
                    if (sb2.length() != 0) {
                        sb2.append(", ");
                    }
                    sb2.append(e2dVar.platform);
                }
                textView3.setText(sb2);
                return;
            }
            return;
        }
        aqb aqbVar = (aqb) tLObject;
        cg0Var.setImageDrawable(a(42, aqbVar));
        StringBuilder sb3 = new StringBuilder();
        if (aqbVar.device_model.length() != 0) {
            sb3.append(aqbVar.device_model);
        }
        if (sb3.length() == 0) {
            if (aqbVar.platform.length() != 0) {
                sb3.append(aqbVar.platform);
            }
            if (aqbVar.system_version.length() != 0) {
                if (aqbVar.platform.length() != 0) {
                    sb3.append(" ");
                }
                sb3.append(aqbVar.system_version);
            }
        }
        textView4.setText(sb3);
        if ((aqbVar.flags & 1) != 0) {
            setTag(Integer.valueOf(aje.C6));
            e1 = ki6.M0(2131747391, null);
        } else {
            setTag(Integer.valueOf(aje.u6));
            e1 = ki6.e1(aqbVar.date_active);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (aqbVar.country.length() != 0) {
            spannableStringBuilder.append((CharSequence) aqbVar.country);
        }
        if (spannableStringBuilder.length() != 0) {
            ct3 ct3Var = new ct3();
            ct3Var.b = nm.M(1.5f);
            ct3Var.c = 7.0f;
            ct3Var.d = 2.0f;
            f = 1.5f;
            spannableStringBuilder.append((CharSequence) " . ").setSpan(ct3Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
        } else {
            f = 1.5f;
        }
        spannableStringBuilder.append((CharSequence) e1);
        textView2.setText(spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) aqbVar.app_name);
        spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) aqbVar.app_version);
        if (aqbVar.sim_bind_primary) {
            ct3 ct3Var2 = new ct3();
            ct3Var2.b = nm.M(f);
            ct3Var2.c = 7.0f;
            ct3Var2.d = 2.0f;
            spannableStringBuilder2.append((CharSequence) " . ").setSpan(ct3Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) ki6.M0(2131744861, null));
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(aje.v0(null, aje.h6, false)), length, spannableStringBuilder2.length(), 33);
        }
        textView3.setText(spannableStringBuilder2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        setContentAlpha(1.0f - this.s.f(false, 0.0f));
        if (this.r) {
            int i = this.a ? 49 : 72;
            canvas.drawLine(ki6.a0 ? 0.0f : nm.M(i), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? nm.M(i) : 0), getMeasuredHeight() - 1, aje.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(!this.a ? 70.0f : 90.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }
}
