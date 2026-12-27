// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ah2 extends zn1 implements ax3 {
    public final ImageReceiver B0;
    public final je0 C0;
    public final int D0;
    public oz5 E0;
    public boolean F0;
    public boolean G0;

    public ah2(krd krdVar, Context context, boolean z) {
        super(krdVar, context, z);
        this.B0 = new ImageReceiver(this);
        this.C0 = new je0((krd) null);
        this.D0 = cx3.q(getCurrentAccount()).k();
    }

    @Override // zn1
    public final void C(Canvas canvas) {
        if (this.F0) {
            this.B0.g(canvas);
        }
    }

    @Override // ax3
    public final void S(String str) {
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize;
        vh7 messageObject = getMessageObject();
        if (messageObject == null || !this.F0 || this.E0 == null) {
            return;
        }
        int size = messageObject.p0.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                tL_photoStrippedSize = null;
                break;
            }
            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) messageObject.p0.get(i);
            if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                tL_photoStrippedSize = (TLRPC.TL_photoStrippedSize) photoSize;
                break;
            }
            i++;
        }
        this.B0.Y(this.E0, "g", oz5.f(tL_photoStrippedSize, messageObject.n0), "50_50_b", this.C0, 0L, null, messageObject, 1);
        cx3.q(getCurrentAccount()).v(this);
    }

    @Override // zn1
    public final boolean X(MotionEvent motionEvent, boolean z) {
        if (z && this.F0) {
            float x = motionEvent.getX() - (this.M / 2.0f);
            float y = motionEvent.getY() - getPaddingTop();
            int action = motionEvent.getAction();
            ImageReceiver imageReceiver = this.B0;
            if (action == 0) {
                if (getDelegate() != null && imageReceiver.G(x, y)) {
                    this.G0 = true;
                    q();
                    return true;
                }
            } else if (this.G0) {
                int action2 = motionEvent.getAction();
                if (action2 == 1) {
                    k();
                    this.G0 = false;
                    if (getDelegate() != null) {
                        getDelegate().p(this);
                        playSoundEffect(0);
                    }
                } else if (action2 != 2) {
                    if (action2 == 3) {
                        k();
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

    @Override // zn1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // zn1, ai0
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

    @Override // zn1, ai0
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

    @Override // zn1
    public int getCardExtraHeight() {
        if (!this.F0) {
            return 0;
        }
        return an.M(10.0f) + an.u;
    }

    @Override // zn1, rw5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // zn1
    public nh7 getCurrentPosition() {
        return null;
    }

    @Override // zn1
    public xd2 getItemType() {
        return xd2.N;
    }

    @Override // zn1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // ax3
    public int getObserverTag() {
        return this.D0;
    }

    @Override // zn1
    public ImageReceiver getPhotoImage() {
        return this.B0;
    }

    @Override // zn1, rw5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // zn1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.B0.H();
    }

    @Override // zn1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cx3.q(getCurrentAccount()).v(this);
        this.B0.J();
    }

    @Override // zn1
    public final void r(vh7 vh7Var, boolean z, boolean z2) {
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize;
        ImageReceiver imageReceiver;
        cx3 q = cx3.q(getCurrentAccount());
        q.v(this);
        TLRPC.VideoSize videoSize = null;
        this.E0 = null;
        this.G0 = false;
        this.F0 = z;
        ImageReceiver imageReceiver2 = this.B0;
        imageReceiver2.e();
        imageReceiver2.y0 = true;
        imageReceiver2.k1 = null;
        if (!z) {
            imageReceiver2.M(0);
            imageReceiver2.f0(null);
            return;
        }
        imageReceiver2.p0(an.u / 2);
        imageReceiver2.M(1);
        long E0 = vh7.E0(vh7Var.k);
        je0 je0Var = this.C0;
        je0Var.j(E0, null, null, null);
        if (vh7Var.k.action instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
            imageReceiver = imageReceiver2;
            imageReceiver.c0(null, null, je0Var, null, vh7Var, 0);
        } else {
            if (vh7Var.I1 == null) {
                int size = vh7Var.p0.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        tL_photoStrippedSize = null;
                        break;
                    }
                    TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) vh7Var.p0.get(i);
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                        tL_photoStrippedSize = (TLRPC.TL_photoStrippedSize) photoSize;
                        break;
                    }
                    i++;
                }
            } else {
                tL_photoStrippedSize = null;
            }
            TLRPC.PhotoSize y = hk4.y(vh7Var.p0, 640, false, null, false);
            if (y != null) {
                TLRPC.Photo photo = vh7Var.k.action.photo;
                if (!photo.video_sizes.isEmpty()) {
                    boolean z3 = pxa.a;
                    if (il6.e(2048)) {
                        TLRPC.VideoSize z4 = hk4.z(1000, photo.video_sizes);
                        if (vh7Var.z0 || q.c(4, z4.size)) {
                            videoSize = z4;
                        } else {
                            this.E0 = oz5.j(z4, photo);
                            q.a(hk4.t(null, z4), vh7Var, this);
                        }
                    }
                }
                if (videoSize != null) {
                    imageReceiver = imageReceiver2;
                    imageReceiver.Y(oz5.j(videoSize, photo), "g", oz5.f(tL_photoStrippedSize, vh7Var.n0), "50_50_b", vh7Var.I1, 0L, null, vh7Var, 1);
                } else {
                    imageReceiver = imageReceiver2;
                    imageReceiver.Y(oz5.f(y, vh7Var.n0), "150_150", oz5.f(tL_photoStrippedSize, vh7Var.n0), "50_50_b", vh7Var.I1, 0L, null, vh7Var, 1);
                }
            } else {
                imageReceiver = imageReceiver2;
                imageReceiver.f0(je0Var);
            }
        }
        imageReceiver.u0(!PhotoViewer.Q0(vh7Var), false);
    }

    @Override // zn1
    public final void s(CharSequence charSequence) {
        if (this.F0) {
            float f = an.u;
            this.B0.h0((getLayoutWidth() - r4) / 2.0f, an.M(19.0f) + getTextHeight(), f, f);
        }
    }

    @Override // ax3
    public final void F(boolean z) {
    }

    @Override // ax3
    public final void i(long j, long j2) {
    }

    @Override // ax3
    public final void n(long j, long j2) {
    }
}
