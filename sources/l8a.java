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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class l8a extends FrameLayout {
    public boolean a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public vf0 f;
    public vf0 h;
    public md0 n;
    public boolean r;
    public un s;
    public LinearLayout w;
    public int x;

    /* JADX WARN: Removed duplicated region for block: B:13:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static mm2 a(int i, qfb qfbVar) {
        String str;
        int i2;
        int i3;
        String lowerCase = qfbVar.platform.toLowerCase();
        if (lowerCase.isEmpty()) {
            lowerCase = qfbVar.system_version.toLowerCase();
        }
        String lowerCase2 = qfbVar.device_model.toLowerCase();
        boolean contains = lowerCase.contains("android");
        int i4 = R.drawable.device_web_other;
        if ((!contains && !lowerCase.contains("ios")) || ((str = qfbVar.app_name) != null && str.toLowerCase().contains("web"))) {
            if (lowerCase2.contains("safari")) {
                i2 = eve.O7;
                i3 = eve.V7;
                i4 = R.drawable.device_web_safari;
            } else if (lowerCase2.contains("edge")) {
                i2 = eve.O7;
                i3 = eve.V7;
                i4 = R.drawable.device_web_edge;
            } else if (lowerCase2.contains("chrome")) {
                i2 = eve.O7;
                i3 = eve.V7;
                i4 = R.drawable.device_web_chrome;
            } else if (lowerCase2.contains("opera")) {
                i2 = eve.O7;
                i3 = eve.V7;
                i4 = R.drawable.device_web_opera;
            } else if (lowerCase2.contains("firefox")) {
                i2 = eve.O7;
                i3 = eve.V7;
                i4 = R.drawable.device_web_firefox;
            } else if (lowerCase2.contains("vivaldi")) {
                i2 = eve.O7;
                i3 = eve.V7;
            }
            Drawable mutate = a.b.getDrawable(i4).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(eve.v0(null, eve.D7, false), PorterDuff.Mode.SRC_IN));
            float f = i;
            int M = pm.M(f);
            int v0 = i2 != -1 ? -16777216 : eve.v0(null, i2, false);
            int v02 = i3 != -1 ? eve.v0(null, i3, false) : -16777216;
            ba baVar = new ba((byte) 3);
            baVar.b = M;
            Paint paint = new Paint(1);
            baVar.c = paint;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, M, new int[]{v0, v02}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            mm2 mm2Var = new mm2(baVar, mutate);
            if (lowerCase.contains("fragment")) {
                mm2Var.e = (int) ((mutate.getIntrinsicWidth() / 44.0f) * f);
                mm2Var.f = (int) ((mutate.getIntrinsicHeight() / 44.0f) * f);
            }
            return mm2Var;
        }
        if (lowerCase.contains("ios")) {
            i4 = lowerCase2.contains("ipad") ? R.drawable.device_tablet_ios : R.drawable.device_phone_ios;
            i2 = eve.N7;
            i3 = eve.U7;
        } else if (lowerCase.contains("windows")) {
            i2 = eve.M7;
            i3 = eve.T7;
            i4 = R.drawable.device_desktop_win;
        } else if (lowerCase.contains("macos")) {
            i2 = eve.M7;
            i3 = eve.T7;
            i4 = R.drawable.device_desktop_osx;
        } else if (lowerCase.contains("android")) {
            i4 = lowerCase2.contains("tab") ? R.drawable.device_tablet_android : R.drawable.device_phone_android;
            i2 = eve.L7;
            i3 = eve.S7;
        } else {
            if (lowerCase.contains("fragment")) {
                i4 = R.drawable.fragment;
            } else if (lowerCase.equalsIgnoreCase("search")) {
                i2 = eve.N7;
                i3 = eve.U7;
                i4 = R.drawable.msg_search;
            } else if (lowerCase.contains("anonymous")) {
                i2 = eve.N7;
                i3 = eve.U7;
                i4 = R.drawable.large_hidden;
            } else if (lowerCase.contains("premiumbot")) {
                i2 = eve.hk;
                i3 = eve.gk;
                i4 = R.drawable.filled_star_plus;
            } else if (lowerCase.contains("ads")) {
                i2 = eve.O7;
                i3 = eve.V7;
                i4 = R.drawable.msg_channel;
            } else if (lowerCase.contains("api")) {
                i2 = eve.L7;
                i3 = eve.S7;
                i4 = R.drawable.filled_paid_broadcast;
            } else if (lowerCase.equals("?")) {
                i4 = R.drawable.msg_emoji_question;
            } else if (qfbVar.app_name.toLowerCase().contains("desktop")) {
                i2 = eve.M7;
                i3 = eve.T7;
                i4 = R.drawable.device_desktop_other;
            } else {
                i2 = eve.O7;
                i3 = eve.V7;
            }
            i2 = -1;
            i3 = -1;
        }
        Drawable mutate2 = a.b.getDrawable(i4).mutate();
        mutate2.setColorFilter(new PorterDuffColorFilter(eve.v0(null, eve.D7, false), PorterDuff.Mode.SRC_IN));
        float f2 = i;
        int M2 = pm.M(f2);
        if (i2 != -1) {
        }
        if (i3 != -1) {
        }
        ba baVar2 = new ba((byte) 3);
        baVar2.b = M2;
        Paint paint2 = new Paint(1);
        baVar2.c = paint2;
        paint2.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, M2, new int[]{v0, v02}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        mm2 mm2Var2 = new mm2(baVar2, mutate2);
        if (lowerCase.contains("fragment")) {
        }
        return mm2Var2;
    }

    public static mm2 b(int i, String str) {
        qfb qfbVar = new qfb();
        qfbVar.device_model = str;
        qfbVar.platform = str;
        qfbVar.app_name = str;
        return a(i, qfbVar);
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
        vf0 vf0Var = this.h;
        if (vf0Var != null) {
            vf0Var.setAlpha(f);
        }
        vf0 vf0Var2 = this.f;
        if (vf0Var2 != null) {
            vf0Var2.setAlpha(1.0f - f);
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
        md0 md0Var = this.n;
        this.r = z;
        vf0 vf0Var = this.h;
        vf0Var.setRoundRadius(pm.M(10.0f));
        if (tLObject instanceof npb) {
            npb npbVar = (npb) tLObject;
            w8d b2 = rd7.w1(i).b2(Long.valueOf(npbVar.bot_id));
            md0Var.p(b2);
            vf0Var.setRoundRadius(pm.M(21.0f));
            vf0Var.h(b2, md0Var);
            textView4.setText(hif.r(b2));
            textView3.setText(md6.M0(2131745083, null));
            if (TLObject.hasFlag(npbVar.flags, 2)) {
                textView2.setText(md6.a0(null, null, 2131745081, md6.x(npbVar.date, false)));
                return;
            }
            return;
        }
        if (!(tLObject instanceof qfb)) {
            if (tLObject instanceof rcd) {
                rcd rcdVar = (rcd) tLObject;
                w8d b22 = rd7.w1(i).b2(Long.valueOf(rcdVar.bot_id));
                textView4.setText(rcdVar.domain);
                if (b22 != null) {
                    md0Var.p(b22);
                    str = hif.k(b22, true);
                    vf0Var.h(b22, md0Var);
                } else {
                    str = "";
                }
                int i2 = eve.u6;
                setTag(Integer.valueOf(i2));
                textView.setText(md6.e1(rcdVar.date_active));
                fwe.X(textView, i2, null);
                StringBuilder sb = new StringBuilder();
                if (rcdVar.ip.length() != 0) {
                    sb.append(rcdVar.ip);
                }
                if (rcdVar.region.length() != 0) {
                    if (sb.length() != 0) {
                        sb.append(" ");
                    }
                    sb.append("— ");
                    sb.append(rcdVar.region);
                }
                textView2.setText(sb);
                StringBuilder sb2 = new StringBuilder();
                if (!TextUtils.isEmpty(str)) {
                    sb2.append(str);
                }
                if (rcdVar.browser.length() != 0) {
                    if (sb2.length() != 0) {
                        sb2.append(", ");
                    }
                    sb2.append(rcdVar.browser);
                }
                if (rcdVar.platform.length() != 0) {
                    if (sb2.length() != 0) {
                        sb2.append(", ");
                    }
                    sb2.append(rcdVar.platform);
                }
                textView3.setText(sb2);
                return;
            }
            return;
        }
        qfb qfbVar = (qfb) tLObject;
        vf0Var.setImageDrawable(a(42, qfbVar));
        StringBuilder sb3 = new StringBuilder();
        if (qfbVar.device_model.length() != 0) {
            sb3.append(qfbVar.device_model);
        }
        if (sb3.length() == 0) {
            if (qfbVar.platform.length() != 0) {
                sb3.append(qfbVar.platform);
            }
            if (qfbVar.system_version.length() != 0) {
                if (qfbVar.platform.length() != 0) {
                    sb3.append(" ");
                }
                sb3.append(qfbVar.system_version);
            }
        }
        textView4.setText(sb3);
        if ((qfbVar.flags & 1) != 0) {
            setTag(Integer.valueOf(eve.C6));
            e1 = md6.M0(2131747358, null);
        } else {
            setTag(Integer.valueOf(eve.u6));
            e1 = md6.e1(qfbVar.date_active);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (qfbVar.country.length() != 0) {
            spannableStringBuilder.append((CharSequence) qfbVar.country);
        }
        if (spannableStringBuilder.length() != 0) {
            dq3 dq3Var = new dq3();
            dq3Var.b = pm.M(1.5f);
            dq3Var.c = 7.0f;
            dq3Var.d = 2.0f;
            f = 1.5f;
            spannableStringBuilder.append((CharSequence) " . ").setSpan(dq3Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
        } else {
            f = 1.5f;
        }
        spannableStringBuilder.append((CharSequence) e1);
        textView2.setText(spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) qfbVar.app_name);
        spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) qfbVar.app_version);
        if (qfbVar.sim_bind_primary) {
            dq3 dq3Var2 = new dq3();
            dq3Var2.b = pm.M(f);
            dq3Var2.c = 7.0f;
            dq3Var2.d = 2.0f;
            spannableStringBuilder2.append((CharSequence) " . ").setSpan(dq3Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) md6.M0(2131744828, null));
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(eve.v0(null, eve.h6, false)), length, spannableStringBuilder2.length(), 33);
        }
        textView3.setText(spannableStringBuilder2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        setContentAlpha(1.0f - this.s.f(false, 0.0f));
        if (this.r) {
            int i = this.a ? 49 : 72;
            canvas.drawLine(md6.a0 ? 0.0f : pm.M(i), getMeasuredHeight() - 1, getMeasuredWidth() - (md6.a0 ? pm.M(i) : 0), getMeasuredHeight() - 1, eve.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(!this.a ? 70.0f : 90.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }
}
