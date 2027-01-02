// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uc2 extends d89 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ Object e;

    public /* synthetic */ uc2(byte b, Context context, Object obj) {
        this.c = b;
        this.e = obj;
        this.d = context;
    }

    @Override // d89
    public final int b() {
        switch (this.c) {
            case 0:
                vc2 vc2Var = (vc2) this.e;
                return (!vc2Var.d.isEmpty() ? vc2Var.n.size() + 1 : 0) + 2;
            default:
                return 14;
        }
    }

    @Override // d89
    public final int d(int i) {
        switch (this.c) {
            case 0:
                if (i == 0) {
                    return 3;
                }
                if (i == 1) {
                    return 0;
                }
                return i != 2 ? 2 : 1;
            default:
                return super.d(i);
        }
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                View view = z89Var.a;
                vc2 vc2Var = (vc2) obj;
                int d = d(i);
                if (d == 0) {
                    mse mseVar = (mse) view;
                    fwe.X(mseVar.getTextView(), eve.v6, null);
                    int i3 = vc2Var.s;
                    if (i3 != 1) {
                        if (i3 != 0) {
                            if (i3 == 2) {
                                mseVar.setText(md6.M0(2131751352, null));
                                break;
                            }
                        } else {
                            mseVar.setText(md6.M0(2131751082, null));
                            break;
                        }
                    } else {
                        mseVar.setText(md6.M0(2131751070, null));
                        break;
                    }
                } else if (d == 1) {
                    ((bh5) view).setText(md6.M0(2131747354, null));
                    break;
                } else if (d == 2) {
                    tfb tfbVar = (tfb) vc2Var.n.get(i - 3);
                    boolean contains = vc2Var.d.contains(tfbVar.reaction);
                    i2 = ((e) vc2Var).currentAccount;
                    ((tc0) view).a(tfbVar, contains, i2);
                    break;
                }
                break;
            default:
                ry7 ry7Var = (ry7) z89Var.a;
                sy7 sy7Var = (sy7) obj;
                ry7Var.getLayoutParams().height = ((sy7Var.getHeight() - sy7Var.getPaddingTop()) - sy7Var.getPaddingBottom()) / 2;
                r98 r98Var = sy7Var.l3;
                if (r98Var != null) {
                    ry7Var.a = r98Var.b(i);
                    ry7Var.invalidate();
                    ry7Var.b = sy7Var.k3 == i ? 1.0f : 0.0f;
                    ry7Var.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                vc2 vc2Var = (vc2) obj;
                if (i == 0) {
                    return new k79(new mse(context));
                }
                if (i == 1) {
                    return new k79(new bh5(context, 23));
                }
                if (i != 3) {
                    return new k79(new tc0(context, false, false));
                }
                FrameLayout frameLayout = new FrameLayout(context);
                pm.F2(vc2Var.r);
                frameLayout.addView(vc2Var.r);
                frameLayout.setLayoutParams(new l89(-1, -2));
                return new k79(frameLayout);
            default:
                return new k79(new ry7((sy7) obj, context));
        }
    }
}
