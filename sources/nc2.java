// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nc2 extends pl1 implements ar3 {
    public final ImageReceiver B0;
    public final md0 C0;
    public final int D0;
    public vo5 E0;
    public boolean F0;
    public boolean G0;

    public nc2(ave aveVar, Context context, boolean z) {
        super(aveVar, context, z);
        this.B0 = new ImageReceiver(this);
        this.C0 = new md0((ave) null);
        this.D0 = cr3.q(getCurrentAccount()).k();
    }

    @Override // pl1
    public final void C(Canvas canvas) {
        if (this.F0) {
            this.B0.g(canvas);
        }
    }

    @Override // ar3
    public final void T(String str) {
        znc zncVar;
        n57 messageObject = getMessageObject();
        if (messageObject == null || !this.F0 || this.E0 == null) {
            return;
        }
        int size = messageObject.p0.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                zncVar = null;
                break;
            }
            qnc qncVar = (qnc) messageObject.p0.get(i);
            if (qncVar instanceof znc) {
                zncVar = (znc) qncVar;
                break;
            }
            i++;
        }
        this.B0.X(this.E0, "g", vo5.f(zncVar, messageObject.n0), "50_50_b", this.C0, 0L, null, messageObject, 1);
        cr3.q(getCurrentAccount()).v(this);
    }

    @Override // pl1
    public final boolean W(MotionEvent motionEvent, boolean z) {
        if (z && this.F0) {
            float x = motionEvent.getX() - (this.M / 2.0f);
            float y = motionEvent.getY() - getPaddingTop();
            int action = motionEvent.getAction();
            ImageReceiver imageReceiver = this.B0;
            if (action == 0) {
                if (getDelegate() != null && imageReceiver.G(x, y)) {
                    this.G0 = true;
                    s();
                    return true;
                }
            } else if (this.G0) {
                int action2 = motionEvent.getAction();
                if (action2 == 1) {
                    m();
                    this.G0 = false;
                    if (getDelegate() != null) {
                        getDelegate().u(this);
                        playSoundEffect(0);
                    }
                } else if (action2 != 2) {
                    if (action2 == 3) {
                        m();
                        this.G0 = false;
                        return true;
                    }
                } else if (!imageReceiver.G(x, y)) {
                    this.G0 = false;
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override // pl1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // pl1, ah0
    public int getBoundsLeft() {
        int boundsLeft = super.getBoundsLeft();
        if (this.F0) {
            ImageReceiver imageReceiver = this.B0;
            if (imageReceiver.U0) {
                return Math.min((this.M / 2) + ((int) imageReceiver.O0), boundsLeft);
            }
        }
        return boundsLeft;
    }

    @Override // pl1, ah0
    public int getBoundsRight() {
        int boundsRight = super.getBoundsRight();
        if (this.F0) {
            ImageReceiver imageReceiver = this.B0;
            if (imageReceiver.U0) {
                return Math.max((this.M / 2) + ((int) imageReceiver.v()), boundsRight);
            }
        }
        return boundsRight;
    }

    @Override // pl1
    public int getCardExtraHeight() {
        if (!this.F0) {
            return 0;
        }
        return pm.M(10.0f) + pm.u;
    }

    @Override // pl1, am5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // pl1
    public f57 getCurrentPosition() {
        return null;
    }

    @Override // pl1
    public s92 getItemType() {
        return s92.N;
    }

    @Override // pl1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // ar3
    public int getObserverTag() {
        return this.D0;
    }

    @Override // pl1
    public ImageReceiver getPhotoImage() {
        return this.B0;
    }

    @Override // pl1, am5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // pl1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.B0.H();
    }

    @Override // pl1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cr3.q(getCurrentAccount()).v(this);
        this.B0.J();
    }

    @Override // pl1
    public final void t(n57 n57Var, boolean z, boolean z2) {
        znc zncVar;
        ImageReceiver imageReceiver;
        cr3 q = cr3.q(getCurrentAccount());
        q.v(this);
        hbd hbdVar = null;
        this.E0 = null;
        this.G0 = false;
        this.F0 = z;
        ImageReceiver imageReceiver2 = this.B0;
        imageReceiver2.e();
        imageReceiver2.y0 = true;
        imageReceiver2.k1 = null;
        if (!z) {
            imageReceiver2.M(0);
            imageReceiver2.e0(null);
            return;
        }
        imageReceiver2.o0(pm.u / 2);
        imageReceiver2.M(1);
        long E0 = n57.E0(n57Var.k);
        md0 md0Var = this.C0;
        md0Var.j(E0, null, null, null);
        if (n57Var.k.action instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
            imageReceiver = imageReceiver2;
            imageReceiver.b0(null, null, md0Var, null, n57Var, 0);
        } else {
            if (n57Var.I1 == null) {
                int size = n57Var.p0.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        zncVar = null;
                        break;
                    }
                    qnc qncVar = (qnc) n57Var.p0.get(i);
                    if (qncVar instanceof znc) {
                        zncVar = (znc) qncVar;
                        break;
                    }
                    i++;
                }
            } else {
                zncVar = null;
            }
            qnc y = sc4.y(n57Var.p0, 640, false, null, false);
            if (y != null) {
                TLRPC.Photo photo = n57Var.k.action.photo;
                if (!photo.video_sizes.isEmpty()) {
                    boolean z3 = yda.a;
                    if (a3i.e(2048)) {
                        hbd z4 = sc4.z(1000, photo.video_sizes);
                        if (n57Var.z0 || q.c(4, z4.size)) {
                            hbdVar = z4;
                        } else {
                            this.E0 = vo5.i(z4, photo);
                            q.a(sc4.t(null, z4), n57Var, this);
                        }
                    }
                }
                if (hbdVar != null) {
                    imageReceiver = imageReceiver2;
                    imageReceiver.X(vo5.i(hbdVar, photo), "g", vo5.f(zncVar, n57Var.n0), "50_50_b", n57Var.I1, 0L, null, n57Var, 1);
                } else {
                    imageReceiver = imageReceiver2;
                    imageReceiver.X(vo5.f(y, n57Var.n0), "150_150", vo5.f(zncVar, n57Var.n0), "50_50_b", n57Var.I1, 0L, null, n57Var, 1);
                }
            } else {
                imageReceiver = imageReceiver2;
                imageReceiver.e0(md0Var);
            }
        }
        imageReceiver.t0(!PhotoViewer.Q0(n57Var), false);
    }

    @Override // pl1
    public final void u(CharSequence charSequence) {
        if (this.F0) {
            float f = pm.u;
            this.B0.g0((getLayoutWidth() - r4) / 2.0f, pm.M(19.0f) + getTextHeight(), f, f);
        }
    }

    @Override // ar3
    public final void F(boolean z) {
    }

    @Override // ar3
    public final void f(long j, long j2) {
    }

    @Override // ar3
    public final void o(long j, long j2) {
    }
}
