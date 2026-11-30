// default package

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class kp0 extends r11 {
    public final trb a;
    public final ip0 b;
    public final jp0 c;
    public final TextView d;
    public final TextView e;
    public lp0 f;
    public int h;

    public kp0(Context context, trb trbVar) {
        super(context, trbVar);
        this.h = 0;
        this.a = trbVar;
        ip0 ip0Var = new ip0(hl.M(10.0f));
        ip0Var.a.setColor(xrb.v0(xrb.wj, trbVar));
        this.b = ip0Var;
        setBackground(ip0Var);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        jp0 jp0Var = new jp0(context, imageView);
        this.c = jp0Var;
        imageView.setImageDrawable(jp0Var);
        addView(imageView, rwe.d(40, 40.0f, 23, 7.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, rwe.d(-1, -2.0f, 23, 54.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i = xrb.yj;
        vsb.X(textView, i, trbVar);
        textView.setTypeface(hl.o());
        TextView m = tn8.m(linearLayout, textView, rwe.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.e = m;
        m.setTextSize(1, 13.0f);
        vsb.X(m, i, trbVar);
        linearLayout.addView(m, rwe.t(-1, -2, 55, 0, 0, 0, 0));
    }

    private void setButton(int i) {
        if (this.h != i) {
            this.h = i;
            if (i == 0) {
                setButton((q11) null);
                return;
            }
            trb trbVar = this.a;
            final byte b = 1;
            if (i == 1) {
                u21 u21Var = new u21(trbVar, getContext(), true);
                u21Var.e(xd6.M0(2131753059, null));
                final byte b2 = 0;
                u21Var.b = new Runnable(this) { // from class: hp0
                    public final /* synthetic */ kp0 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        File file;
                        byte b3 = b2;
                        kp0 kp0Var = this.b;
                        switch (b3) {
                            case 0:
                                w21 bulletin = kp0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                lp0 lp0Var = kp0Var.f;
                                if (lp0Var != null) {
                                    lp0Var.a();
                                    break;
                                }
                                break;
                            default:
                                w21 bulletin2 = kp0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                lp0 lp0Var2 = kp0Var.f;
                                if (lp0Var2 != null && (file = lp0Var2.d) != null && file.exists()) {
                                    File file2 = lp0Var2.d;
                                    hl.t2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
                                    break;
                                }
                                break;
                        }
                    }
                };
                if (getBulletin() != null) {
                    u21Var.d = getBulletin();
                }
                setButton(u21Var);
                return;
            }
            if (i == 2) {
                u21 u21Var2 = new u21(trbVar, getContext(), true);
                u21Var2.e(xd6.M0(2131753058, null));
                u21Var2.b = new Runnable(this) { // from class: hp0
                    public final /* synthetic */ kp0 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        File file;
                        byte b3 = b;
                        kp0 kp0Var = this.b;
                        switch (b3) {
                            case 0:
                                w21 bulletin = kp0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                lp0 lp0Var = kp0Var.f;
                                if (lp0Var != null) {
                                    lp0Var.a();
                                    break;
                                }
                                break;
                            default:
                                w21 bulletin2 = kp0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                lp0 lp0Var2 = kp0Var.f;
                                if (lp0Var2 != null && (file = lp0Var2.d) != null && file.exists()) {
                                    File file2 = lp0Var2.d;
                                    hl.t2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
                                    break;
                                }
                                break;
                        }
                    }
                };
                if (getBulletin() != null) {
                    u21Var2.d = getBulletin();
                }
                setButton(u21Var2);
            }
        }
    }

    public final boolean g(lp0 lp0Var) {
        lp0 lp0Var2 = this.f;
        jp0 jp0Var = this.c;
        if (lp0Var2 != lp0Var) {
            mm mmVar = jp0Var.k;
            jp0Var.h = false;
            mmVar.getClass();
            mmVar.e(true, 0.0f);
            p59 p59Var = jp0Var.l;
            if (p59Var != null) {
                p59Var.x(true);
                jp0Var.l = null;
            }
            mm mmVar2 = jp0Var.i;
            jp0Var.f = false;
            mmVar2.getClass();
            mmVar2.e(true, 0.0f);
        }
        this.f = lp0Var;
        this.d.setText(lp0Var.c);
        boolean c = lp0Var.c();
        TextView textView = this.e;
        if (c) {
            Pair b = lp0Var.b();
            jp0Var.getClass();
            boolean z = ((Long) b.second).longValue() > 0;
            jp0Var.f = z;
            if (z) {
                jp0Var.g = Utilities.i(((Long) b.first).longValue() / ((Long) b.second).longValue(), 1.0f, 0.0f);
            }
            jp0Var.invalidateSelf();
            if (((Long) b.first).longValue() <= 0) {
                textView.setText(xd6.M0(2131753056, null));
            } else {
                long longValue = ((Long) b.second).longValue();
                Object obj = b.first;
                if (longValue <= 0) {
                    textView.setText(hl.j0(((Long) obj).longValue(), false, false));
                } else {
                    textView.setText(hl.j0(((Long) obj).longValue(), false, false) + " / " + hl.j0(((Long) b.second).longValue(), false, false));
                }
            }
            setButton(1);
            return false;
        }
        if (lp0Var.i) {
            w21 bulletin = getBulletin();
            if (bulletin != null) {
                bulletin.b();
            }
            return true;
        }
        if (lp0Var.h) {
            textView.setText(xd6.M0(2131753057, null));
            setButton(2);
            if (!jp0Var.h) {
                jp0Var.h = true;
                p59 p59Var2 = new p59(R.raw.contact_check, hl.M(40.0f), hl.M(40.0f));
                jp0Var.l = p59Var2;
                p59Var2.M(jp0Var.a);
                jp0Var.l.E(true);
                jp0Var.l.start();
                jp0Var.g = 1.0f;
            }
            w21 bulletin2 = getBulletin();
            if (bulletin2 != null) {
                bulletin2.i(false);
                bulletin2.j = 5000;
                bulletin2.i(true);
            }
        }
        return false;
    }

    @Override // r11, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(68.0f), TLObject.FLAG_30));
    }

    public void setArrow(int i) {
        ip0 ip0Var = this.b;
        ip0Var.getClass();
        boolean z = i >= 0;
        ip0Var.e = z;
        if (z) {
            ip0Var.f = i;
        }
        ip0Var.invalidateSelf();
    }

    @Override // a21, qrb
    public final void updateColors() {
        super.updateColors();
        ip0 ip0Var = this.b;
        if (ip0Var != null) {
            try {
                ip0Var.a.setColor(xrb.v0(xrb.wj, this.a));
                ip0Var.invalidateSelf();
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }
}
