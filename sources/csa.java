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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class csa extends FrameLayout {
    public boolean a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public yg0 f;
    public yg0 h;
    public le0 n;
    public boolean r;
    public io s;
    public LinearLayout w;
    public int x;

    public static sr2 a(int i, String str) {
        TLRPC.TL_authorization tL_authorization = new TLRPC.TL_authorization();
        tL_authorization.device_model = str;
        tL_authorization.platform = str;
        tL_authorization.app_name = str;
        return b(i, tL_authorization);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static sr2 b(int i, TLRPC.TL_authorization tL_authorization) {
        String str;
        int i2;
        int i3;
        String lowerCase = tL_authorization.platform.toLowerCase();
        if (lowerCase.isEmpty()) {
            lowerCase = tL_authorization.system_version.toLowerCase();
        }
        String lowerCase2 = tL_authorization.device_model.toLowerCase();
        boolean contains = lowerCase.contains("android");
        int i4 = R.drawable.device_web_other;
        if ((!contains && !lowerCase.contains("ios")) || ((str = tL_authorization.app_name) != null && str.toLowerCase().contains("web"))) {
            if (lowerCase2.contains("safari")) {
                i2 = l8c.O7;
                i3 = l8c.V7;
                i4 = R.drawable.device_web_safari;
            } else if (lowerCase2.contains("edge")) {
                i2 = l8c.O7;
                i3 = l8c.V7;
                i4 = R.drawable.device_web_edge;
            } else if (lowerCase2.contains("chrome")) {
                i2 = l8c.O7;
                i3 = l8c.V7;
                i4 = R.drawable.device_web_chrome;
            } else if (lowerCase2.contains("opera")) {
                i2 = l8c.O7;
                i3 = l8c.V7;
                i4 = R.drawable.device_web_opera;
            } else if (lowerCase2.contains("firefox")) {
                i2 = l8c.O7;
                i3 = l8c.V7;
                i4 = R.drawable.device_web_firefox;
            } else if (lowerCase2.contains("vivaldi")) {
                i2 = l8c.O7;
                i3 = l8c.V7;
            }
            Drawable mutate = a.b.getDrawable(i4).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(l8c.v0(null, l8c.D7, false), PorterDuff.Mode.SRC_IN));
            float f = i;
            int M = cn.M(f);
            int v0 = i2 != -1 ? -16777216 : l8c.v0(null, i2, false);
            int v02 = i3 != -1 ? l8c.v0(null, i3, false) : -16777216;
            ba baVar = new ba((byte) 3);
            baVar.b = M;
            Paint paint = new Paint(1);
            baVar.c = paint;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, M, new int[]{v0, v02}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            sr2 sr2Var = new sr2(baVar, mutate);
            if (lowerCase.contains("fragment")) {
                sr2Var.e = (int) ((mutate.getIntrinsicWidth() / 44.0f) * f);
                sr2Var.f = (int) ((mutate.getIntrinsicHeight() / 44.0f) * f);
            }
            return sr2Var;
        }
        if (lowerCase.contains("ios")) {
            i4 = lowerCase2.contains("ipad") ? R.drawable.device_tablet_ios : R.drawable.device_phone_ios;
            i2 = l8c.N7;
            i3 = l8c.U7;
        } else if (lowerCase.contains("windows")) {
            i2 = l8c.M7;
            i3 = l8c.T7;
            i4 = R.drawable.device_desktop_win;
        } else if (lowerCase.contains("macos")) {
            i2 = l8c.M7;
            i3 = l8c.T7;
            i4 = R.drawable.device_desktop_osx;
        } else if (lowerCase.contains("android")) {
            i4 = lowerCase2.contains("tab") ? R.drawable.device_tablet_android : R.drawable.device_phone_android;
            i2 = l8c.L7;
            i3 = l8c.S7;
        } else {
            if (lowerCase.contains("fragment")) {
                i4 = R.drawable.fragment;
            } else if (lowerCase.equalsIgnoreCase("search")) {
                i2 = l8c.N7;
                i3 = l8c.U7;
                i4 = R.drawable.msg_search;
            } else if (lowerCase.contains("anonymous")) {
                i2 = l8c.N7;
                i3 = l8c.U7;
                i4 = R.drawable.large_hidden;
            } else if (lowerCase.contains("premiumbot")) {
                i2 = l8c.hk;
                i3 = l8c.gk;
                i4 = R.drawable.filled_star_plus;
            } else if (lowerCase.contains("ads")) {
                i2 = l8c.O7;
                i3 = l8c.V7;
                i4 = R.drawable.msg_channel;
            } else if (lowerCase.contains("api")) {
                i2 = l8c.L7;
                i3 = l8c.S7;
                i4 = R.drawable.filled_paid_broadcast;
            } else if (lowerCase.equals("?")) {
                i4 = R.drawable.msg_emoji_question;
            } else if (tL_authorization.app_name.toLowerCase().contains("desktop")) {
                i2 = l8c.M7;
                i3 = l8c.T7;
                i4 = R.drawable.device_desktop_other;
            } else {
                i2 = l8c.O7;
                i3 = l8c.V7;
            }
            i2 = -1;
            i3 = -1;
        }
        Drawable mutate2 = a.b.getDrawable(i4).mutate();
        mutate2.setColorFilter(new PorterDuffColorFilter(l8c.v0(null, l8c.D7, false), PorterDuff.Mode.SRC_IN));
        float f2 = i;
        int M2 = cn.M(f2);
        if (i2 != -1) {
        }
        if (i3 != -1) {
        }
        ba baVar2 = new ba((byte) 3);
        baVar2.b = M2;
        Paint paint2 = new Paint(1);
        baVar2.c = paint2;
        paint2.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, M2, new int[]{v0, v02}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        sr2 sr2Var2 = new sr2(baVar2, mutate2);
        if (lowerCase.contains("fragment")) {
        }
        return sr2Var2;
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
        yg0 yg0Var = this.h;
        if (yg0Var != null) {
            yg0Var.setAlpha(f);
        }
        yg0 yg0Var2 = this.f;
        if (yg0Var2 != null) {
            yg0Var2.setAlpha(1.0f - f);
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
        le0 le0Var = this.n;
        this.r = z;
        yg0 yg0Var = this.h;
        yg0Var.setRoundRadius(cn.M(10.0f));
        if (tLObject instanceof TL_account.TL_connectedBot) {
            TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) tLObject;
            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(tL_connectedBot.bot_id));
            le0Var.q(a2);
            yg0Var.setRoundRadius(cn.M(21.0f));
            yg0Var.g(a2, le0Var);
            textView4.setText(uwc.r(a2));
            textView3.setText(xo6.M0(2131745113, null));
            if (TLObject.hasFlag(tL_connectedBot.flags, 2)) {
                textView2.setText(xo6.a0(null, null, 2131745111, xo6.x(tL_connectedBot.date, false)));
                return;
            }
            return;
        }
        if (!(tLObject instanceof TLRPC.TL_authorization)) {
            if (tLObject instanceof TLRPC.TL_webAuthorization) {
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) tLObject;
                TLRPC.User a22 = pq7.v1(i).a2(Long.valueOf(tL_webAuthorization.bot_id));
                textView4.setText(tL_webAuthorization.domain);
                if (a22 != null) {
                    le0Var.q(a22);
                    str = uwc.k(a22, true);
                    yg0Var.g(a22, le0Var);
                } else {
                    str = "";
                }
                int i2 = l8c.u6;
                setTag(Integer.valueOf(i2));
                textView.setText(xo6.e1(tL_webAuthorization.date_active));
                n9c.X(textView, i2, null);
                StringBuilder sb = new StringBuilder();
                if (tL_webAuthorization.ip.length() != 0) {
                    sb.append(tL_webAuthorization.ip);
                }
                if (tL_webAuthorization.region.length() != 0) {
                    if (sb.length() != 0) {
                        sb.append(" ");
                    }
                    sb.append("— ");
                    sb.append(tL_webAuthorization.region);
                }
                textView2.setText(sb);
                StringBuilder sb2 = new StringBuilder();
                if (!TextUtils.isEmpty(str)) {
                    sb2.append(str);
                }
                if (tL_webAuthorization.browser.length() != 0) {
                    if (sb2.length() != 0) {
                        sb2.append(", ");
                    }
                    sb2.append(tL_webAuthorization.browser);
                }
                if (tL_webAuthorization.platform.length() != 0) {
                    if (sb2.length() != 0) {
                        sb2.append(", ");
                    }
                    sb2.append(tL_webAuthorization.platform);
                }
                textView3.setText(sb2);
                return;
            }
            return;
        }
        TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) tLObject;
        yg0Var.setImageDrawable(b(42, tL_authorization));
        StringBuilder sb3 = new StringBuilder();
        if (tL_authorization.device_model.length() != 0) {
            sb3.append(tL_authorization.device_model);
        }
        if (sb3.length() == 0) {
            if (tL_authorization.platform.length() != 0) {
                sb3.append(tL_authorization.platform);
            }
            if (tL_authorization.system_version.length() != 0) {
                if (tL_authorization.platform.length() != 0) {
                    sb3.append(" ");
                }
                sb3.append(tL_authorization.system_version);
            }
        }
        textView4.setText(sb3);
        if ((tL_authorization.flags & 1) != 0) {
            setTag(Integer.valueOf(l8c.C6));
            e1 = xo6.M0(2131747388, null);
        } else {
            setTag(Integer.valueOf(l8c.u6));
            e1 = xo6.e1(tL_authorization.date_active);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (tL_authorization.country.length() != 0) {
            spannableStringBuilder.append((CharSequence) tL_authorization.country);
        }
        if (spannableStringBuilder.length() != 0) {
            kw3 kw3Var = new kw3();
            kw3Var.b = cn.M(1.5f);
            kw3Var.c = 7.0f;
            kw3Var.d = 2.0f;
            f = 1.5f;
            spannableStringBuilder.append((CharSequence) " . ").setSpan(kw3Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
        } else {
            f = 1.5f;
        }
        spannableStringBuilder.append((CharSequence) e1);
        textView2.setText(spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) tL_authorization.app_name);
        spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) tL_authorization.app_version);
        if (tL_authorization.sim_bind_primary) {
            kw3 kw3Var2 = new kw3();
            kw3Var2.b = cn.M(f);
            kw3Var2.c = 7.0f;
            kw3Var2.d = 2.0f;
            spannableStringBuilder2.append((CharSequence) " . ").setSpan(kw3Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) xo6.M0(2131744858, null));
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(l8c.v0(null, l8c.h6, false)), length, spannableStringBuilder2.length(), 33);
        }
        textView3.setText(spannableStringBuilder2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        setContentAlpha(1.0f - this.s.f(false, 0.0f));
        if (this.r) {
            int i = this.a ? 49 : 72;
            canvas.drawLine(xo6.a0 ? 0.0f : cn.M(i), getMeasuredHeight() - 1, getMeasuredWidth() - (xo6.a0 ? cn.M(i) : 0), getMeasuredHeight() - 1, l8c.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(!this.a ? 70.0f : 90.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }
}
