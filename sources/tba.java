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
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class tba extends FrameLayout {
    public boolean a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public de0 f;
    public de0 h;
    public rb0 n;
    public boolean r;
    public lm s;
    public LinearLayout w;
    public int x;

    public static in2 a(int i, String str) {
        TLRPC.TL_authorization tL_authorization = new TLRPC.TL_authorization();
        tL_authorization.device_model = str;
        tL_authorization.platform = str;
        tL_authorization.app_name = str;
        return b(i, tL_authorization);
    }

    public static in2 b(int i, TLRPC.TL_authorization tL_authorization) {
        int i2;
        int i3;
        int i4;
        String lowerCase = tL_authorization.platform.toLowerCase();
        if (lowerCase.isEmpty()) {
            lowerCase = tL_authorization.system_version.toLowerCase();
        }
        String lowerCase2 = tL_authorization.device_model.toLowerCase();
        if (lowerCase2.contains("safari")) {
            i2 = pqb.U7;
            i3 = pqb.b8;
            i4 = R.drawable.device_web_safari;
        } else if (lowerCase2.contains("edge")) {
            i2 = pqb.U7;
            i3 = pqb.b8;
            i4 = R.drawable.device_web_edge;
        } else if (lowerCase2.contains("chrome")) {
            i2 = pqb.U7;
            i3 = pqb.b8;
            i4 = R.drawable.device_web_chrome;
        } else if (lowerCase2.contains("opera")) {
            i2 = pqb.U7;
            i3 = pqb.b8;
            i4 = R.drawable.device_web_opera;
        } else if (lowerCase2.contains("firefox")) {
            i2 = pqb.U7;
            i3 = pqb.b8;
            i4 = R.drawable.device_web_firefox;
        } else {
            if (lowerCase2.contains("vivaldi")) {
                i2 = pqb.U7;
                i3 = pqb.b8;
            } else if (lowerCase.contains("ios")) {
                i4 = lowerCase2.contains("ipad") ? R.drawable.device_tablet_ios : R.drawable.device_phone_ios;
                i2 = pqb.T7;
                i3 = pqb.a8;
            } else if (lowerCase.contains("windows")) {
                i2 = pqb.S7;
                i3 = pqb.Z7;
                i4 = R.drawable.device_desktop_win;
            } else if (lowerCase.contains("macos")) {
                i2 = pqb.S7;
                i3 = pqb.Z7;
                i4 = R.drawable.device_desktop_osx;
            } else if (lowerCase.contains("android")) {
                i4 = lowerCase2.contains("tab") ? R.drawable.device_tablet_android : R.drawable.device_phone_android;
                i2 = pqb.R7;
                i3 = pqb.Y7;
            } else {
                if (lowerCase.contains("fragment")) {
                    i4 = R.drawable.fragment;
                } else if (lowerCase.equalsIgnoreCase("search")) {
                    i2 = pqb.T7;
                    i3 = pqb.a8;
                    i4 = R.drawable.msg_search;
                } else if (lowerCase.contains("anonymous")) {
                    i2 = pqb.T7;
                    i3 = pqb.a8;
                    i4 = R.drawable.large_hidden;
                } else if (lowerCase.contains("premiumbot")) {
                    i2 = pqb.pk;
                    i3 = pqb.ok;
                    i4 = R.drawable.filled_star_plus;
                } else if (lowerCase.contains("ads")) {
                    i2 = pqb.U7;
                    i3 = pqb.b8;
                    i4 = R.drawable.msg_channel;
                } else if (lowerCase.contains("api")) {
                    i2 = pqb.R7;
                    i3 = pqb.Y7;
                    i4 = R.drawable.filled_paid_broadcast;
                } else if (lowerCase.equals("?")) {
                    i4 = R.drawable.msg_emoji_question;
                } else if (tL_authorization.app_name.toLowerCase().contains("desktop")) {
                    i2 = pqb.S7;
                    i3 = pqb.Z7;
                    i4 = R.drawable.device_desktop_other;
                } else {
                    i2 = pqb.U7;
                    i3 = pqb.b8;
                }
                i2 = -1;
                i3 = -1;
            }
            i4 = R.drawable.device_web_other;
        }
        Drawable mutate = a.b.getDrawable(i4).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(pqb.w0(null, pqb.J7, false), PorterDuff.Mode.SRC_IN));
        float f = i;
        int M = gl.M(f);
        int w0 = i2 == -1 ? -16777216 : pqb.w0(null, i2, false);
        int w02 = i3 != -1 ? pqb.w0(null, i3, false) : -16777216;
        x9 x9Var = new x9((byte) 1);
        x9Var.b = M;
        Paint paint = new Paint(1);
        x9Var.c = paint;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, M, new int[]{w0, w02}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        in2 in2Var = new in2(x9Var, mutate);
        if (lowerCase != null && lowerCase.contains("fragment")) {
            in2Var.e = (int) ((mutate.getIntrinsicWidth() / 44.0f) * f);
            in2Var.f = (int) ((mutate.getIntrinsicHeight() / 44.0f) * f);
        }
        return in2Var;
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
        de0 de0Var = this.h;
        if (de0Var != null) {
            de0Var.setAlpha(f);
        }
        de0 de0Var2 = this.f;
        if (de0Var2 != null) {
            de0Var2.setAlpha(1.0f - f);
        }
        LinearLayout linearLayout = this.w;
        if (linearLayout != null) {
            linearLayout.setAlpha(f);
        }
    }

    public final void c(TLObject tLObject, boolean z) {
        String str;
        String e1;
        TextView textView = this.c;
        TextView textView2 = this.e;
        TextView textView3 = this.d;
        TextView textView4 = this.b;
        int i = this.x;
        rb0 rb0Var = this.n;
        this.r = z;
        de0 de0Var = this.h;
        de0Var.setRoundRadius(gl.M(10.0f));
        if (tLObject instanceof TL_account.TL_connectedBot) {
            TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) tLObject;
            TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(tL_connectedBot.bot_id));
            rb0Var.q(X1);
            de0Var.setRoundRadius(gl.M(21.0f));
            de0Var.g(X1, rb0Var);
            textView4.setText(cec.r(X1));
            textView3.setText(sc6.M0(2131745280, null));
            if (TLObject.hasFlag(tL_connectedBot.flags, 2)) {
                textView2.setText(sc6.a0(null, null, 2131745278, sc6.x(tL_connectedBot.date, false)));
                return;
            }
            return;
        }
        if (tLObject instanceof TLRPC.TL_authorization) {
            TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) tLObject;
            de0Var.setImageDrawable(b(42, tL_authorization));
            StringBuilder sb = new StringBuilder();
            if (tL_authorization.device_model.length() != 0) {
                sb.append(tL_authorization.device_model);
            }
            if (sb.length() == 0) {
                if (tL_authorization.platform.length() != 0) {
                    sb.append(tL_authorization.platform);
                }
                if (tL_authorization.system_version.length() != 0) {
                    if (tL_authorization.platform.length() != 0) {
                        sb.append(" ");
                    }
                    sb.append(tL_authorization.system_version);
                }
            }
            textView4.setText(sb);
            if ((tL_authorization.flags & 1) != 0) {
                setTag(Integer.valueOf(pqb.I6));
                e1 = sc6.M0(2131747545, null);
            } else {
                setTag(Integer.valueOf(pqb.A6));
                e1 = sc6.e1(tL_authorization.date_active);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (tL_authorization.country.length() != 0) {
                spannableStringBuilder.append((CharSequence) tL_authorization.country);
            }
            if (spannableStringBuilder.length() != 0) {
                xp3 xp3Var = new xp3();
                xp3Var.b = gl.M(1.5f);
                xp3Var.c = 7.0f;
                xp3Var.d = 2.0f;
                spannableStringBuilder.append((CharSequence) " . ").setSpan(xp3Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
            }
            spannableStringBuilder.append((CharSequence) e1);
            textView2.setText(spannableStringBuilder);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(tL_authorization.app_name);
            sb2.append(" ");
            sb2.append(tL_authorization.app_version);
            textView3.setText(sb2);
            return;
        }
        if (tLObject instanceof TLRPC.TL_webAuthorization) {
            TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) tLObject;
            TLRPC.User X12 = ce7.s1(i).X1(Long.valueOf(tL_webAuthorization.bot_id));
            textView4.setText(tL_webAuthorization.domain);
            if (X12 != null) {
                rb0Var.q(X12);
                str = cec.k(X12, true);
                de0Var.g(X12, rb0Var);
            } else {
                str = "";
            }
            int i2 = pqb.A6;
            setTag(Integer.valueOf(i2));
            textView.setText(sc6.e1(tL_webAuthorization.date_active));
            nrb.X(textView, i2, null);
            StringBuilder sb3 = new StringBuilder();
            if (tL_webAuthorization.ip.length() != 0) {
                sb3.append(tL_webAuthorization.ip);
            }
            if (tL_webAuthorization.region.length() != 0) {
                if (sb3.length() != 0) {
                    sb3.append(" ");
                }
                sb3.append("— ");
                sb3.append(tL_webAuthorization.region);
            }
            textView2.setText(sb3);
            StringBuilder sb4 = new StringBuilder();
            if (!TextUtils.isEmpty(str)) {
                sb4.append(str);
            }
            if (tL_webAuthorization.browser.length() != 0) {
                if (sb4.length() != 0) {
                    sb4.append(", ");
                }
                sb4.append(tL_webAuthorization.browser);
            }
            if (tL_webAuthorization.platform.length() != 0) {
                if (sb4.length() != 0) {
                    sb4.append(", ");
                }
                sb4.append(tL_webAuthorization.platform);
            }
            textView3.setText(sb4);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        setContentAlpha(1.0f - this.s.e(false, 0.0f));
        if (this.r) {
            int i = this.a ? 49 : 72;
            canvas.drawLine(sc6.a0 ? 0.0f : gl.M(i), getMeasuredHeight() - 1, getMeasuredWidth() - (sc6.a0 ? gl.M(i) : 0), getMeasuredHeight() - 1, pqb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(!this.a ? 70.0f : 90.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }
}
