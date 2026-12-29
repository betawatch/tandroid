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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gja extends FrameLayout {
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
    public static wo2 a(int i, isb isbVar) {
        String str;
        int i2;
        int i3;
        String lowerCase = isbVar.platform.toLowerCase();
        if (lowerCase.isEmpty()) {
            lowerCase = isbVar.system_version.toLowerCase();
        }
        String lowerCase2 = isbVar.device_model.toLowerCase();
        boolean contains = lowerCase.contains("android");
        int i4 = R.drawable.device_web_other;
        if ((!contains && !lowerCase.contains("ios")) || ((str = isbVar.app_name) != null && str.toLowerCase().contains("web"))) {
            if (lowerCase2.contains("safari")) {
                i2 = yle.O7;
                i3 = yle.V7;
                i4 = R.drawable.device_web_safari;
            } else if (lowerCase2.contains("edge")) {
                i2 = yle.O7;
                i3 = yle.V7;
                i4 = R.drawable.device_web_edge;
            } else if (lowerCase2.contains("chrome")) {
                i2 = yle.O7;
                i3 = yle.V7;
                i4 = R.drawable.device_web_chrome;
            } else if (lowerCase2.contains("opera")) {
                i2 = yle.O7;
                i3 = yle.V7;
                i4 = R.drawable.device_web_opera;
            } else if (lowerCase2.contains("firefox")) {
                i2 = yle.O7;
                i3 = yle.V7;
                i4 = R.drawable.device_web_firefox;
            } else if (lowerCase2.contains("vivaldi")) {
                i2 = yle.O7;
                i3 = yle.V7;
            }
            Drawable mutate = a.b.getDrawable(i4).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(yle.v0(null, yle.D7, false), PorterDuff.Mode.SRC_IN));
            float f = i;
            int M = nm.M(f);
            int v0 = i2 != -1 ? -16777216 : yle.v0(null, i2, false);
            int v02 = i3 != -1 ? yle.v0(null, i3, false) : -16777216;
            z9 z9Var = new z9((byte) 3);
            z9Var.b = M;
            Paint paint = new Paint(1);
            z9Var.c = paint;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, M, new int[]{v0, v02}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            wo2 wo2Var = new wo2(z9Var, mutate);
            if (lowerCase.contains("fragment")) {
                wo2Var.e = (int) ((mutate.getIntrinsicWidth() / 44.0f) * f);
                wo2Var.f = (int) ((mutate.getIntrinsicHeight() / 44.0f) * f);
            }
            return wo2Var;
        }
        if (lowerCase.contains("ios")) {
            i4 = lowerCase2.contains("ipad") ? R.drawable.device_tablet_ios : R.drawable.device_phone_ios;
            i2 = yle.N7;
            i3 = yle.U7;
        } else if (lowerCase.contains("windows")) {
            i2 = yle.M7;
            i3 = yle.T7;
            i4 = R.drawable.device_desktop_win;
        } else if (lowerCase.contains("macos")) {
            i2 = yle.M7;
            i3 = yle.T7;
            i4 = R.drawable.device_desktop_osx;
        } else if (lowerCase.contains("android")) {
            i4 = lowerCase2.contains("tab") ? R.drawable.device_tablet_android : R.drawable.device_phone_android;
            i2 = yle.L7;
            i3 = yle.S7;
        } else {
            if (lowerCase.contains("fragment")) {
                i4 = R.drawable.fragment;
            } else if (lowerCase.equalsIgnoreCase("search")) {
                i2 = yle.N7;
                i3 = yle.U7;
                i4 = R.drawable.msg_search;
            } else if (lowerCase.contains("anonymous")) {
                i2 = yle.N7;
                i3 = yle.U7;
                i4 = R.drawable.large_hidden;
            } else if (lowerCase.contains("premiumbot")) {
                i2 = yle.hk;
                i3 = yle.gk;
                i4 = R.drawable.filled_star_plus;
            } else if (lowerCase.contains("ads")) {
                i2 = yle.O7;
                i3 = yle.V7;
                i4 = R.drawable.msg_channel;
            } else if (lowerCase.contains("api")) {
                i2 = yle.L7;
                i3 = yle.S7;
                i4 = R.drawable.filled_paid_broadcast;
            } else if (lowerCase.equals("?")) {
                i4 = R.drawable.msg_emoji_question;
            } else if (isbVar.app_name.toLowerCase().contains("desktop")) {
                i2 = yle.M7;
                i3 = yle.T7;
                i4 = R.drawable.device_desktop_other;
            } else {
                i2 = yle.O7;
                i3 = yle.V7;
            }
            i2 = -1;
            i3 = -1;
        }
        Drawable mutate2 = a.b.getDrawable(i4).mutate();
        mutate2.setColorFilter(new PorterDuffColorFilter(yle.v0(null, yle.D7, false), PorterDuff.Mode.SRC_IN));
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
        wo2 wo2Var2 = new wo2(z9Var2, mutate2);
        if (lowerCase.contains("fragment")) {
        }
        return wo2Var2;
    }

    public static wo2 b(int i, String str) {
        isb isbVar = new isb();
        isbVar.device_model = str;
        isbVar.platform = str;
        isbVar.app_name = str;
        return a(i, isbVar);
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
        if (tLObject instanceof xzb) {
            xzb xzbVar = (xzb) tLObject;
            k2d b2 = mk7.w1(i).b2(Long.valueOf(xzbVar.bot_id));
            sd0Var.p(b2);
            cg0Var.setRoundRadius(nm.M(21.0f));
            cg0Var.g(b2, sd0Var);
            textView4.setText(faf.r(b2));
            textView3.setText(fj6.M0(2131745083, null));
            if (TLObject.hasFlag(xzbVar.flags, 2)) {
                textView2.setText(fj6.a0(null, null, 2131745081, fj6.x(xzbVar.date, false)));
                return;
            }
            return;
        }
        if (!(tLObject instanceof isb)) {
            if (tLObject instanceof y4d) {
                y4d y4dVar = (y4d) tLObject;
                k2d b22 = mk7.w1(i).b2(Long.valueOf(y4dVar.bot_id));
                textView4.setText(y4dVar.domain);
                if (b22 != null) {
                    sd0Var.p(b22);
                    str = faf.k(b22, true);
                    cg0Var.g(b22, sd0Var);
                } else {
                    str = "";
                }
                int i2 = yle.u6;
                setTag(Integer.valueOf(i2));
                textView.setText(fj6.e1(y4dVar.date_active));
                ane.X(textView, i2, null);
                StringBuilder sb = new StringBuilder();
                if (y4dVar.ip.length() != 0) {
                    sb.append(y4dVar.ip);
                }
                if (y4dVar.region.length() != 0) {
                    if (sb.length() != 0) {
                        sb.append(" ");
                    }
                    sb.append("— ");
                    sb.append(y4dVar.region);
                }
                textView2.setText(sb);
                StringBuilder sb2 = new StringBuilder();
                if (!TextUtils.isEmpty(str)) {
                    sb2.append(str);
                }
                if (y4dVar.browser.length() != 0) {
                    if (sb2.length() != 0) {
                        sb2.append(", ");
                    }
                    sb2.append(y4dVar.browser);
                }
                if (y4dVar.platform.length() != 0) {
                    if (sb2.length() != 0) {
                        sb2.append(", ");
                    }
                    sb2.append(y4dVar.platform);
                }
                textView3.setText(sb2);
                return;
            }
            return;
        }
        isb isbVar = (isb) tLObject;
        cg0Var.setImageDrawable(a(42, isbVar));
        StringBuilder sb3 = new StringBuilder();
        if (isbVar.device_model.length() != 0) {
            sb3.append(isbVar.device_model);
        }
        if (sb3.length() == 0) {
            if (isbVar.platform.length() != 0) {
                sb3.append(isbVar.platform);
            }
            if (isbVar.system_version.length() != 0) {
                if (isbVar.platform.length() != 0) {
                    sb3.append(" ");
                }
                sb3.append(isbVar.system_version);
            }
        }
        textView4.setText(sb3);
        if ((isbVar.flags & 1) != 0) {
            setTag(Integer.valueOf(yle.C6));
            e1 = fj6.M0(2131747358, null);
        } else {
            setTag(Integer.valueOf(yle.u6));
            e1 = fj6.e1(isbVar.date_active);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (isbVar.country.length() != 0) {
            spannableStringBuilder.append((CharSequence) isbVar.country);
        }
        if (spannableStringBuilder.length() != 0) {
            dt3 dt3Var = new dt3();
            dt3Var.b = nm.M(1.5f);
            dt3Var.c = 7.0f;
            dt3Var.d = 2.0f;
            f = 1.5f;
            spannableStringBuilder.append((CharSequence) " . ").setSpan(dt3Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
        } else {
            f = 1.5f;
        }
        spannableStringBuilder.append((CharSequence) e1);
        textView2.setText(spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) isbVar.app_name);
        spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) isbVar.app_version);
        if (isbVar.sim_bind_primary) {
            dt3 dt3Var2 = new dt3();
            dt3Var2.b = nm.M(f);
            dt3Var2.c = 7.0f;
            dt3Var2.d = 2.0f;
            spannableStringBuilder2.append((CharSequence) " . ").setSpan(dt3Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) fj6.M0(2131744828, null));
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(yle.v0(null, yle.h6, false)), length, spannableStringBuilder2.length(), 33);
        }
        textView3.setText(spannableStringBuilder2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        setContentAlpha(1.0f - this.s.f(false, 0.0f));
        if (this.r) {
            int i = this.a ? 49 : 72;
            canvas.drawLine(fj6.a0 ? 0.0f : nm.M(i), getMeasuredHeight() - 1, getMeasuredWidth() - (fj6.a0 ? nm.M(i) : 0), getMeasuredHeight() - 1, yle.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(!this.a ? 70.0f : 90.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }
}
