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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class gr0 extends k31 {
    public final ule a;
    public final er0 b;
    public final fr0 c;
    public final TextView d;
    public final TextView e;
    public hr0 f;
    public int h;

    public gr0(Context context, ule uleVar) {
        super(context, uleVar);
        this.h = 0;
        this.a = uleVar;
        er0 er0Var = new er0(nm.M(10.0f));
        er0Var.a.setColor(yle.u0(yle.oj, uleVar));
        this.b = er0Var;
        setBackground(er0Var);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        fr0 fr0Var = new fr0(context, imageView);
        this.c = fr0Var;
        imageView.setImageDrawable(fr0Var);
        addView(imageView, euh.d(40, 40.0f, 23, 7.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, euh.d(-1, -2.0f, 23, 54.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i = yle.qj;
        ane.X(textView, i, uleVar);
        textView.setTypeface(nm.o());
        TextView l = y69.l(linearLayout, textView, euh.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.e = l;
        l.setTextSize(1, 13.0f);
        ane.X(l, i, uleVar);
        linearLayout.addView(l, euh.t(-1, -2, 55, 0, 0, 0, 0));
    }

    private void setButton(int i) {
        if (this.h != i) {
            this.h = i;
            if (i == 0) {
                setButton((j31) null);
                return;
            }
            ule uleVar = this.a;
            final byte b = 1;
            if (i == 1) {
                m41 m41Var = new m41(uleVar, getContext(), true);
                m41Var.e(fj6.M0(2131753029, null));
                final byte b2 = 0;
                m41Var.b = new Runnable(this) { // from class: dr0
                    public final /* synthetic */ gr0 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        File file;
                        byte b3 = b2;
                        gr0 gr0Var = this.b;
                        switch (b3) {
                            case 0:
                                o41 bulletin = gr0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                hr0 hr0Var = gr0Var.f;
                                if (hr0Var != null) {
                                    hr0Var.a();
                                    break;
                                }
                                break;
                            default:
                                o41 bulletin2 = gr0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                hr0 hr0Var2 = gr0Var.f;
                                if (hr0Var2 != null && (file = hr0Var2.d) != null && file.exists()) {
                                    File file2 = hr0Var2.d;
                                    nm.w2(file2, file2.getName(), null, LaunchActivity.N1, null, true);
                                    break;
                                }
                                break;
                        }
                    }
                };
                if (getBulletin() != null) {
                    m41Var.d = getBulletin();
                }
                setButton(m41Var);
                return;
            }
            if (i == 2) {
                m41 m41Var2 = new m41(uleVar, getContext(), true);
                m41Var2.e(fj6.M0(2131753028, null));
                m41Var2.b = new Runnable(this) { // from class: dr0
                    public final /* synthetic */ gr0 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        File file;
                        byte b3 = b;
                        gr0 gr0Var = this.b;
                        switch (b3) {
                            case 0:
                                o41 bulletin = gr0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                hr0 hr0Var = gr0Var.f;
                                if (hr0Var != null) {
                                    hr0Var.a();
                                    break;
                                }
                                break;
                            default:
                                o41 bulletin2 = gr0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                hr0 hr0Var2 = gr0Var.f;
                                if (hr0Var2 != null && (file = hr0Var2.d) != null && file.exists()) {
                                    File file2 = hr0Var2.d;
                                    nm.w2(file2, file2.getName(), null, LaunchActivity.N1, null, true);
                                    break;
                                }
                                break;
                        }
                    }
                };
                if (getBulletin() != null) {
                    m41Var2.d = getBulletin();
                }
                setButton(m41Var2);
            }
        }
    }

    public final boolean g(hr0 hr0Var) {
        hr0 hr0Var2 = this.f;
        fr0 fr0Var = this.c;
        if (hr0Var2 != hr0Var) {
            sn snVar = fr0Var.k;
            fr0Var.h = false;
            snVar.getClass();
            snVar.f(true, 0.0f);
            ic9 ic9Var = fr0Var.l;
            if (ic9Var != null) {
                ic9Var.y(true);
                fr0Var.l = null;
            }
            sn snVar2 = fr0Var.i;
            fr0Var.f = false;
            snVar2.getClass();
            snVar2.f(true, 0.0f);
        }
        this.f = hr0Var;
        this.d.setText(hr0Var.c);
        boolean c = hr0Var.c();
        TextView textView = this.e;
        if (c) {
            Pair b = hr0Var.b();
            fr0Var.getClass();
            boolean z = ((Long) b.second).longValue() > 0;
            fr0Var.f = z;
            if (z) {
                fr0Var.g = Utilities.i(((Long) b.first).longValue() / ((Long) b.second).longValue(), 1.0f, 0.0f);
            }
            fr0Var.invalidateSelf();
            if (((Long) b.first).longValue() <= 0) {
                textView.setText(fj6.M0(2131753026, null));
            } else {
                long longValue = ((Long) b.second).longValue();
                Object obj = b.first;
                if (longValue <= 0) {
                    textView.setText(nm.j0(((Long) obj).longValue(), false, false));
                } else {
                    textView.setText(nm.j0(((Long) obj).longValue(), false, false) + " / " + nm.j0(((Long) b.second).longValue(), false, false));
                }
            }
            setButton(1);
            return false;
        }
        if (hr0Var.i) {
            o41 bulletin = getBulletin();
            if (bulletin != null) {
                bulletin.b();
            }
            return true;
        }
        if (hr0Var.h) {
            textView.setText(fj6.M0(2131753027, null));
            setButton(2);
            if (!fr0Var.h) {
                fr0Var.h = true;
                ic9 ic9Var2 = new ic9(R.raw.contact_check, nm.M(40.0f), nm.M(40.0f));
                fr0Var.l = ic9Var2;
                ic9Var2.N(fr0Var.a);
                fr0Var.l.F(true);
                fr0Var.l.start();
                fr0Var.g = 1.0f;
            }
            o41 bulletin2 = getBulletin();
            if (bulletin2 != null) {
                bulletin2.i(false);
                bulletin2.j = 5000;
                bulletin2.i(true);
            }
        }
        return false;
    }

    @Override // k31, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(68.0f), TLObject.FLAG_30));
    }

    public void setArrow(int i) {
        er0 er0Var = this.b;
        er0Var.getClass();
        boolean z = i >= 0;
        er0Var.e = z;
        if (z) {
            er0Var.f = i;
        }
        er0Var.invalidateSelf();
    }

    @Override // t31, rle
    public final void updateColors() {
        super.updateColors();
        er0 er0Var = this.b;
        if (er0Var != null) {
            try {
                er0Var.a.setColor(yle.u0(yle.oj, this.a));
                er0Var.invalidateSelf();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }
}
