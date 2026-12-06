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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class nq0 extends u21 {
    public final nvb a;
    public final lq0 b;
    public final mq0 c;
    public final TextView d;
    public final TextView e;
    public oq0 f;
    public int h;

    public nq0(Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.h = 0;
        this.a = nvbVar;
        lq0 lq0Var = new lq0(ul.M(10.0f));
        lq0Var.a.setColor(svb.w0(svb.uj, nvbVar));
        this.b = lq0Var;
        setBackground(lq0Var);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        mq0 mq0Var = new mq0(context, imageView);
        this.c = mq0Var;
        imageView.setImageDrawable(mq0Var);
        addView(imageView, n0f.d(40, 40.0f, 23, 7.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, n0f.d(-1, -2.0f, 23, 54.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i = svb.wj;
        qwb.X(textView, i, nvbVar);
        textView.setTypeface(ul.o());
        TextView m = er8.m(linearLayout, textView, n0f.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.e = m;
        m.setTextSize(1, 13.0f);
        qwb.X(m, i, nvbVar);
        linearLayout.addView(m, n0f.t(-1, -2, 55, 0, 0, 0, 0));
    }

    private void setButton(int i) {
        if (this.h != i) {
            this.h = i;
            if (i == 0) {
                setButton((t21) null);
                return;
            }
            nvb nvbVar = this.a;
            final byte b = 1;
            if (i == 1) {
                x31 x31Var = new x31(nvbVar, getContext(), true);
                x31Var.e(fg6.M0(2131753060, null));
                final byte b2 = 0;
                x31Var.b = new Runnable(this) { // from class: kq0
                    public final /* synthetic */ nq0 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        File file;
                        byte b3 = b2;
                        nq0 nq0Var = this.b;
                        switch (b3) {
                            case 0:
                                z31 bulletin = nq0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                oq0 oq0Var = nq0Var.f;
                                if (oq0Var != null) {
                                    oq0Var.a();
                                    break;
                                }
                                break;
                            default:
                                z31 bulletin2 = nq0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                oq0 oq0Var2 = nq0Var.f;
                                if (oq0Var2 != null && (file = oq0Var2.d) != null && file.exists()) {
                                    File file2 = oq0Var2.d;
                                    ul.u2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
                                    break;
                                }
                                break;
                        }
                    }
                };
                if (getBulletin() != null) {
                    x31Var.d = getBulletin();
                }
                setButton(x31Var);
                return;
            }
            if (i == 2) {
                x31 x31Var2 = new x31(nvbVar, getContext(), true);
                x31Var2.e(fg6.M0(2131753059, null));
                x31Var2.b = new Runnable(this) { // from class: kq0
                    public final /* synthetic */ nq0 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        File file;
                        byte b3 = b;
                        nq0 nq0Var = this.b;
                        switch (b3) {
                            case 0:
                                z31 bulletin = nq0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                oq0 oq0Var = nq0Var.f;
                                if (oq0Var != null) {
                                    oq0Var.a();
                                    break;
                                }
                                break;
                            default:
                                z31 bulletin2 = nq0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                oq0 oq0Var2 = nq0Var.f;
                                if (oq0Var2 != null && (file = oq0Var2.d) != null && file.exists()) {
                                    File file2 = oq0Var2.d;
                                    ul.u2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
                                    break;
                                }
                                break;
                        }
                    }
                };
                if (getBulletin() != null) {
                    x31Var2.d = getBulletin();
                }
                setButton(x31Var2);
            }
        }
    }

    public final boolean g(oq0 oq0Var) {
        oq0 oq0Var2 = this.f;
        mq0 mq0Var = this.c;
        if (oq0Var2 != oq0Var) {
            zm zmVar = mq0Var.k;
            mq0Var.h = false;
            zmVar.getClass();
            zmVar.e(true, 0.0f);
            d99 d99Var = mq0Var.l;
            if (d99Var != null) {
                d99Var.y(true);
                mq0Var.l = null;
            }
            zm zmVar2 = mq0Var.i;
            mq0Var.f = false;
            zmVar2.getClass();
            zmVar2.e(true, 0.0f);
        }
        this.f = oq0Var;
        this.d.setText(oq0Var.c);
        boolean c = oq0Var.c();
        TextView textView = this.e;
        if (c) {
            Pair b = oq0Var.b();
            mq0Var.getClass();
            boolean z = ((Long) b.second).longValue() > 0;
            mq0Var.f = z;
            if (z) {
                mq0Var.g = Utilities.i(((Long) b.first).longValue() / ((Long) b.second).longValue(), 1.0f, 0.0f);
            }
            mq0Var.invalidateSelf();
            if (((Long) b.first).longValue() <= 0) {
                textView.setText(fg6.M0(2131753057, null));
            } else {
                long longValue = ((Long) b.second).longValue();
                Object obj = b.first;
                if (longValue <= 0) {
                    textView.setText(ul.j0(((Long) obj).longValue(), false, false));
                } else {
                    textView.setText(ul.j0(((Long) obj).longValue(), false, false) + " / " + ul.j0(((Long) b.second).longValue(), false, false));
                }
            }
            setButton(1);
            return false;
        }
        if (oq0Var.i) {
            z31 bulletin = getBulletin();
            if (bulletin != null) {
                bulletin.b();
            }
            return true;
        }
        if (oq0Var.h) {
            textView.setText(fg6.M0(2131753058, null));
            setButton(2);
            if (!mq0Var.h) {
                mq0Var.h = true;
                d99 d99Var2 = new d99(R.raw.contact_check, ul.M(40.0f), ul.M(40.0f));
                mq0Var.l = d99Var2;
                d99Var2.N(mq0Var.a);
                mq0Var.l.F(true);
                mq0Var.l.start();
                mq0Var.g = 1.0f;
            }
            z31 bulletin2 = getBulletin();
            if (bulletin2 != null) {
                bulletin2.i(false);
                bulletin2.j = 5000;
                bulletin2.i(true);
            }
        }
        return false;
    }

    @Override // u21, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(68.0f), TLObject.FLAG_30));
    }

    public void setArrow(int i) {
        lq0 lq0Var = this.b;
        lq0Var.getClass();
        boolean z = i >= 0;
        lq0Var.e = z;
        if (z) {
            lq0Var.f = i;
        }
        lq0Var.invalidateSelf();
    }

    @Override // d31, kvb
    public final void updateColors() {
        super.updateColors();
        lq0 lq0Var = this.b;
        if (lq0Var != null) {
            try {
                lq0Var.a.setColor(svb.w0(svb.uj, this.a));
                lq0Var.invalidateSelf();
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }
}
