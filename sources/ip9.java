// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ip9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mq9 b;
    public final /* synthetic */ nm0 c;

    public /* synthetic */ ip9(mq9 mq9Var, nm0 nm0Var, byte b) {
        this.a = b;
        this.b = mq9Var;
        this.c = nm0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nm0 nm0Var = this.c;
        mq9 mq9Var = this.b;
        switch (b) {
            case 0:
                mq9Var.i3(nm0Var);
                break;
            case 1:
                View L1 = mq9Var.L1(nm0Var);
                if (L1 instanceof hu9) {
                    hu9 hu9Var = (hu9) L1;
                    hu9Var.A();
                    hu9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 2:
                mq9Var.i3(nm0Var);
                break;
            case 3:
                mq9Var.h3(nm0Var, true);
                break;
            case 4:
                mq9Var.h3(nm0Var, false);
                break;
            case 5:
                mq9Var.h3(nm0Var, true);
                break;
            case 6:
                mq9Var.i3(nm0Var);
                break;
            case 7:
                mq9Var.g3(nm0Var, false);
                break;
            case 8:
                mq9Var.g3(nm0Var, true);
                break;
            case 9:
                mq9Var.g3(nm0Var, true);
                break;
            case 10:
                mq9Var.i3(nm0Var);
                break;
            case 11:
                mq9Var.h3(nm0Var, false);
                break;
            case 12:
                mq9Var.g3(nm0Var, true);
                break;
            case 13:
                KeyEvent.Callback L12 = mq9Var.L1(nm0Var);
                if (L12 instanceof bhe) {
                    mq9Var.y3.a0(0, 0, (bhe) L12);
                    break;
                }
                break;
            case 14:
                KeyEvent.Callback L13 = mq9Var.L1(nm0Var);
                if (L13 instanceof bhe) {
                    mq9Var.y3.a0(0, L13 instanceof hu9 ? ((hu9) L13).getEditText().length() : 0, (bhe) L13);
                    break;
                }
                break;
            case 15:
                mq9Var.k3(nm0Var);
                break;
            case 16:
                mq9Var.i3(nm0Var);
                break;
            case 17:
                View L14 = mq9Var.L1(nm0Var);
                if (!(L14 instanceof hu9)) {
                    if (L14 instanceof ut9) {
                        ut9 ut9Var = (ut9) L14;
                        if (ut9Var.getGrid().getChildCount() > 0) {
                            View childAt = ut9Var.getGrid().getChildAt(0);
                            if (childAt instanceof xt9) {
                                ((xt9) childAt).a.P();
                                break;
                            }
                        }
                    }
                } else {
                    hu9 hu9Var2 = (hu9) L14;
                    hu9Var2.A();
                    hu9Var2.getEditText().setSelection(hu9Var2.getEditText().length());
                    break;
                }
                break;
            case 18:
                mq9Var.j3(nm0Var);
                break;
            case 19:
                View L15 = mq9Var.L1(nm0Var);
                if (L15 instanceof rn9) {
                    ((rn9) L15).d.P();
                    break;
                }
                break;
            case 20:
                mq9Var.j3(nm0Var);
                break;
            case 21:
                View L16 = mq9Var.L1(nm0Var);
                if (L16 instanceof hu9) {
                    hu9 hu9Var3 = (hu9) L16;
                    hu9Var3.A();
                    hu9Var3.getEditText().setSelection(0);
                    break;
                }
                break;
            case 22:
                mq9Var.m5(nm0Var, "");
                break;
            case 23:
                mq9Var.j3(nm0Var);
                break;
            case 24:
                View L17 = mq9Var.L1(nm0Var);
                if (L17 instanceof hu9) {
                    hu9 hu9Var4 = (hu9) L17;
                    hu9Var4.A();
                    hu9Var4.getEditText().setSelection(0);
                    break;
                }
                break;
            case 25:
                mq9Var.i3(nm0Var);
                break;
            case 26:
                mq9Var.i3(nm0Var);
                break;
            case 27:
                mq9Var.i3(nm0Var);
                break;
            case 28:
                mq9Var.i3(nm0Var);
                break;
            default:
                mq9Var.i3(nm0Var);
                break;
        }
    }
}
