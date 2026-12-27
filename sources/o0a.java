// default package

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o0a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r0a b;

    public /* synthetic */ o0a(r0a r0aVar, byte b) {
        this.a = b;
        this.b = r0aVar;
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
        final r0a r0aVar = this.b;
        final byte b3 = 0;
        switch (b) {
            case 0:
                ArrayList arrayList = r0aVar.I;
                int indexOf = arrayList.indexOf(view);
                if (r0aVar.R != null && r0aVar.a != null) {
                    List o = r0aVar.o();
                    if (indexOf >= 0 && indexOf < o.size() && indexOf < arrayList.size()) {
                        final sd7 sd7Var = (sd7) o.get(indexOf);
                        y66 z0 = r0aVar.R.a.s3.z0((View) arrayList.get(indexOf));
                        if (sd7Var.n) {
                            i = R.drawable.msg_spoiler_off;
                            i2 = 2131751353;
                        } else {
                            i = R.drawable.msg_spoiler;
                            i2 = 2131751077;
                        }
                        z0.b(i, qo6.M0(i2, null), new Runnable() { // from class: p0a
                            @Override // java.lang.Runnable
                            public final void run() {
                                jn0 jn0Var3;
                                jn0 jn0Var4;
                                byte b4 = b3;
                                sd7 sd7Var2 = sd7Var;
                                r0a r0aVar2 = r0aVar;
                                switch (b4) {
                                    case 0:
                                        nz9 nz9Var = r0aVar2.R;
                                        if (nz9Var != null && (jn0Var3 = r0aVar2.a) != null) {
                                            uz9 uz9Var = nz9Var.a;
                                            iy9 iy9Var = uz9Var.U3;
                                            if (iy9Var != null) {
                                                iy9Var.d();
                                            }
                                            sd7Var2.n = !sd7Var2.n;
                                            TL_iv.PageBlock S3 = uz9.S3(jn0Var3, sd7Var2);
                                            if (S3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) S3).spoiler = sd7Var2.n;
                                            } else if (S3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) S3).spoiler = sd7Var2.n;
                                            }
                                            uz9Var.x4(jn0Var3);
                                            iy9 iy9Var2 = uz9Var.U3;
                                            if (iy9Var2 != null) {
                                                iy9Var2.h();
                                            }
                                            uz9Var.s3.onContentChanged();
                                            break;
                                        }
                                        break;
                                    default:
                                        nz9 nz9Var2 = r0aVar2.R;
                                        if (nz9Var2 != null && (jn0Var4 = r0aVar2.a) != null) {
                                            nz9Var2.a.w2(jn0Var4, sd7Var2);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, false);
                        z0.b(R.drawable.msg_delete, qo6.M0(2131751521, null), new Runnable() { // from class: p0a
                            @Override // java.lang.Runnable
                            public final void run() {
                                jn0 jn0Var3;
                                jn0 jn0Var4;
                                byte b4 = b2;
                                sd7 sd7Var2 = sd7Var;
                                r0a r0aVar2 = r0aVar;
                                switch (b4) {
                                    case 0:
                                        nz9 nz9Var = r0aVar2.R;
                                        if (nz9Var != null && (jn0Var3 = r0aVar2.a) != null) {
                                            uz9 uz9Var = nz9Var.a;
                                            iy9 iy9Var = uz9Var.U3;
                                            if (iy9Var != null) {
                                                iy9Var.d();
                                            }
                                            sd7Var2.n = !sd7Var2.n;
                                            TL_iv.PageBlock S3 = uz9.S3(jn0Var3, sd7Var2);
                                            if (S3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) S3).spoiler = sd7Var2.n;
                                            } else if (S3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) S3).spoiler = sd7Var2.n;
                                            }
                                            uz9Var.x4(jn0Var3);
                                            iy9 iy9Var2 = uz9Var.U3;
                                            if (iy9Var2 != null) {
                                                iy9Var2.h();
                                            }
                                            uz9Var.s3.onContentChanged();
                                            break;
                                        }
                                        break;
                                    default:
                                        nz9 nz9Var2 = r0aVar2.R;
                                        if (nz9Var2 != null && (jn0Var4 = r0aVar2.a) != null) {
                                            nz9Var2.a.w2(jn0Var4, sd7Var2);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, true);
                        z0.d0(0.0f, -an.M(38.0f));
                        if (r0aVar.L) {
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
                nz9 nz9Var = r0aVar.R;
                if (nz9Var != null && (jn0Var = r0aVar.a) != null) {
                    uz9 uz9Var = nz9Var.a;
                    uz9Var.m4 = jn0Var;
                    uz9Var.s3.L(0);
                    break;
                }
                break;
            default:
                nz9 nz9Var2 = r0aVar.R;
                if (nz9Var2 != null && (jn0Var2 = r0aVar.a) != null) {
                    uz9 uz9Var2 = nz9Var2.a;
                    if (uz9.G3(jn0Var2.b)) {
                        iy9 iy9Var = uz9Var2.U3;
                        if (iy9Var != null) {
                            iy9Var.d();
                        }
                        ArrayList<TL_iv.PageBlock> l3 = uz9.l3(jn0Var2.b);
                        TL_iv.PageBlock pageBlock = jn0Var2.b;
                        k6c k6cVar = pageBlock.caption;
                        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                            TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                            if (l3 == null) {
                                l3 = new ArrayList<>();
                            }
                            pageblockcollage.items = l3;
                            pageblockcollage.caption = k6cVar;
                            pageblockslideshow = pageblockcollage;
                        } else {
                            TL_iv.pageBlockSlideshow pageblockslideshow2 = new TL_iv.pageBlockSlideshow();
                            if (l3 == null) {
                                l3 = new ArrayList<>();
                            }
                            pageblockslideshow2.items = l3;
                            pageblockslideshow2.caption = k6cVar;
                            pageblockslideshow = pageblockslideshow2;
                        }
                        jn0Var2.b = pageblockslideshow;
                        iy9 iy9Var2 = uz9Var2.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.h();
                        }
                        View L1 = uz9Var2.L1(jn0Var2);
                        if (L1 instanceof r0a) {
                            r0a r0aVar2 = (r0a) L1;
                            ValueAnimator valueAnimator = r0aVar2.m0;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                r0aVar2.m0 = null;
                            }
                            if (r0aVar2.getParent() != null) {
                                r0aVar2.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            VelocityTracker velocityTracker = r0aVar2.l0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                r0aVar2.l0 = null;
                            }
                            r0aVar2.d0 = 0;
                            r0aVar2.e0 = 0.0f;
                            r0aVar2.q(true);
                            r0aVar2.requestLayout();
                            r0aVar2.invalidate();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
