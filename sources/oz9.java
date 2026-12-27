// default package

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oz9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rz9 b;

    public /* synthetic */ oz9(rz9 rz9Var, byte b) {
        this.a = b;
        this.b = rz9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        int i2;
        jn0 jn0Var;
        jn0 jn0Var2;
        TL_iv.pageBlockSlideshow pageblockslideshow;
        byte b = this.a;
        final byte b2 = 1;
        final rz9 rz9Var = this.b;
        final byte b3 = 0;
        switch (b) {
            case 0:
                ArrayList arrayList = rz9Var.I;
                int indexOf = arrayList.indexOf(view);
                if (rz9Var.R != null && rz9Var.a != null) {
                    List o = rz9Var.o();
                    if (indexOf >= 0 && indexOf < o.size() && indexOf < arrayList.size()) {
                        final ed7 ed7Var = (ed7) o.get(indexOf);
                        w66 z0 = rz9Var.R.a.s3.z0((View) arrayList.get(indexOf));
                        if (ed7Var.n) {
                            i = R.drawable.msg_spoiler_off;
                            i2 = 2131751353;
                        } else {
                            i = R.drawable.msg_spoiler;
                            i2 = 2131751077;
                        }
                        z0.b(i, oo6.M0(i2, null), new Runnable() { // from class: pz9
                            @Override // java.lang.Runnable
                            public final void run() {
                                jn0 jn0Var3;
                                jn0 jn0Var4;
                                byte b4 = b3;
                                ed7 ed7Var2 = ed7Var;
                                rz9 rz9Var2 = rz9Var;
                                switch (b4) {
                                    case 0:
                                        ny9 ny9Var = rz9Var2.R;
                                        if (ny9Var != null && (jn0Var3 = rz9Var2.a) != null) {
                                            uy9 uy9Var = ny9Var.a;
                                            jx9 jx9Var = uy9Var.U3;
                                            if (jx9Var != null) {
                                                jx9Var.d();
                                            }
                                            ed7Var2.n = !ed7Var2.n;
                                            TL_iv.PageBlock S3 = uy9.S3(jn0Var3, ed7Var2);
                                            if (S3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) S3).spoiler = ed7Var2.n;
                                            } else if (S3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) S3).spoiler = ed7Var2.n;
                                            }
                                            uy9Var.x4(jn0Var3);
                                            jx9 jx9Var2 = uy9Var.U3;
                                            if (jx9Var2 != null) {
                                                jx9Var2.h();
                                            }
                                            uy9Var.s3.onContentChanged();
                                            break;
                                        }
                                        break;
                                    default:
                                        ny9 ny9Var2 = rz9Var2.R;
                                        if (ny9Var2 != null && (jn0Var4 = rz9Var2.a) != null) {
                                            ny9Var2.a.w2(jn0Var4, ed7Var2);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, false);
                        z0.b(R.drawable.msg_delete, oo6.M0(2131751521, null), new Runnable() { // from class: pz9
                            @Override // java.lang.Runnable
                            public final void run() {
                                jn0 jn0Var3;
                                jn0 jn0Var4;
                                byte b4 = b2;
                                ed7 ed7Var2 = ed7Var;
                                rz9 rz9Var2 = rz9Var;
                                switch (b4) {
                                    case 0:
                                        ny9 ny9Var = rz9Var2.R;
                                        if (ny9Var != null && (jn0Var3 = rz9Var2.a) != null) {
                                            uy9 uy9Var = ny9Var.a;
                                            jx9 jx9Var = uy9Var.U3;
                                            if (jx9Var != null) {
                                                jx9Var.d();
                                            }
                                            ed7Var2.n = !ed7Var2.n;
                                            TL_iv.PageBlock S3 = uy9.S3(jn0Var3, ed7Var2);
                                            if (S3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) S3).spoiler = ed7Var2.n;
                                            } else if (S3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) S3).spoiler = ed7Var2.n;
                                            }
                                            uy9Var.x4(jn0Var3);
                                            jx9 jx9Var2 = uy9Var.U3;
                                            if (jx9Var2 != null) {
                                                jx9Var2.h();
                                            }
                                            uy9Var.s3.onContentChanged();
                                            break;
                                        }
                                        break;
                                    default:
                                        ny9 ny9Var2 = rz9Var2.R;
                                        if (ny9Var2 != null && (jn0Var4 = rz9Var2.a) != null) {
                                            ny9Var2.a.w2(jn0Var4, ed7Var2);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, true);
                        z0.d0(0.0f, -an.M(38.0f));
                        if (rz9Var.L) {
                            z0.u = false;
                            z0.v = true;
                            z0.s = (short) 0;
                        }
                        z0.c0();
                        break;
                    }
                }
                break;
            case 1:
                ny9 ny9Var = rz9Var.R;
                if (ny9Var != null && (jn0Var = rz9Var.a) != null) {
                    uy9 uy9Var = ny9Var.a;
                    uy9Var.m4 = jn0Var;
                    uy9Var.s3.L(0);
                    break;
                }
                break;
            default:
                ny9 ny9Var2 = rz9Var.R;
                if (ny9Var2 != null && (jn0Var2 = rz9Var.a) != null) {
                    uy9 uy9Var2 = ny9Var2.a;
                    if (uy9.G3(jn0Var2.b)) {
                        jx9 jx9Var = uy9Var2.U3;
                        if (jx9Var != null) {
                            jx9Var.d();
                        }
                        ArrayList<TL_iv.PageBlock> l3 = uy9.l3(jn0Var2.b);
                        TL_iv.PageBlock pageBlock = jn0Var2.b;
                        c5c c5cVar = pageBlock.caption;
                        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                            TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                            if (l3 == null) {
                                l3 = new ArrayList<>();
                            }
                            pageblockcollage.items = l3;
                            pageblockcollage.caption = c5cVar;
                            pageblockslideshow = pageblockcollage;
                        } else {
                            TL_iv.pageBlockSlideshow pageblockslideshow2 = new TL_iv.pageBlockSlideshow();
                            if (l3 == null) {
                                l3 = new ArrayList<>();
                            }
                            pageblockslideshow2.items = l3;
                            pageblockslideshow2.caption = c5cVar;
                            pageblockslideshow = pageblockslideshow2;
                        }
                        jn0Var2.b = pageblockslideshow;
                        jx9 jx9Var2 = uy9Var2.U3;
                        if (jx9Var2 != null) {
                            jx9Var2.h();
                        }
                        View L1 = uy9Var2.L1(jn0Var2);
                        if (L1 instanceof rz9) {
                            rz9 rz9Var2 = (rz9) L1;
                            ValueAnimator valueAnimator = rz9Var2.m0;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                rz9Var2.m0 = null;
                            }
                            if (rz9Var2.getParent() != null) {
                                rz9Var2.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            VelocityTracker velocityTracker = rz9Var2.l0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                rz9Var2.l0 = null;
                            }
                            rz9Var2.d0 = 0;
                            rz9Var2.e0 = 0.0f;
                            rz9Var2.q(true);
                            rz9Var2.requestLayout();
                            rz9Var2.invalidate();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
