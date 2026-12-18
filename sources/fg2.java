// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fg2 extends hn1 implements zv3 {
    public final ImageReceiver B0;
    public final ld0 C0;
    public final int D0;
    public qy5 E0;
    public boolean F0;
    public boolean G0;

    public fg2(f6c f6cVar, Context context, boolean z) {
        super(f6cVar, context, z);
        this.B0 = new ImageReceiver(this);
        this.C0 = new ld0((f6c) null);
        this.D0 = bw3.q(getCurrentAccount()).k();
    }

    @Override // hn1
    public final void G(Canvas canvas) {
        if (this.F0) {
            this.B0.g(canvas);
        }
    }

    @Override // zv3
    public final void S(String str) {
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize;
        ug7 messageObject = getMessageObject();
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
        this.B0.Y(this.E0, "g", qy5.f(tL_photoStrippedSize, messageObject.n0), "50_50_b", this.C0, 0L, null, messageObject, 1);
        bw3.q(getCurrentAccount()).v(this);
    }

    @Override // hn1
    public final boolean Z(MotionEvent motionEvent, boolean z) {
        if (z && this.F0) {
            float x = motionEvent.getX() - (this.M / 2.0f);
            float y = motionEvent.getY() - getPaddingTop();
            int action = motionEvent.getAction();
            ImageReceiver imageReceiver = this.B0;
            if (action == 0) {
                if (getDelegate() != null && imageReceiver.G(x, y)) {
                    this.G0 = true;
                    t();
                    return true;
                }
            } else if (this.G0) {
                int action2 = motionEvent.getAction();
                if (action2 == 1) {
                    o();
                    this.G0 = false;
                    if (getDelegate() != null) {
                        getDelegate().q(this);
                        playSoundEffect(0);
                    }
                } else if (action2 != 2) {
                    if (action2 == 3) {
                        o();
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

    @Override // hn1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // hn1, ch0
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

    @Override // hn1, ch0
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

    @Override // hn1
    public int getCardExtraHeight() {
        if (!this.F0) {
            return 0;
        }
        return cm.M(10.0f) + cm.u;
    }

    @Override // hn1, tv5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // hn1
    public mg7 getCurrentPosition() {
        return null;
    }

    @Override // hn1
    public ed2 getItemType() {
        return ed2.N;
    }

    @Override // hn1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // zv3
    public int getObserverTag() {
        return this.D0;
    }

    @Override // hn1
    public ImageReceiver getPhotoImage() {
        return this.B0;
    }

    @Override // hn1, tv5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // hn1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.B0.H();
    }

    @Override // hn1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bw3.q(getCurrentAccount()).v(this);
        this.B0.J();
    }

    @Override // hn1
    public final void v(ug7 ug7Var, boolean z, boolean z2) {
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize;
        ImageReceiver imageReceiver;
        bw3 q = bw3.q(getCurrentAccount());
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
        imageReceiver2.p0(cm.u / 2);
        imageReceiver2.M(1);
        long B0 = ug7.B0(ug7Var.k);
        ld0 ld0Var = this.C0;
        ld0Var.j(B0, null, null, null);
        if (ug7Var.k.action instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
            imageReceiver = imageReceiver2;
            imageReceiver.c0(null, null, ld0Var, null, ug7Var, 0);
        } else {
            if (ug7Var.I1 == null) {
                int size = ug7Var.p0.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        tL_photoStrippedSize = null;
                        break;
                    }
                    TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) ug7Var.p0.get(i);
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                        tL_photoStrippedSize = (TLRPC.TL_photoStrippedSize) photoSize;
                        break;
                    }
                    i++;
                }
            } else {
                tL_photoStrippedSize = null;
            }
            TLRPC.PhotoSize x = kj4.x(ug7Var.p0, 640, false, null, false);
            if (x != null) {
                TLRPC.Photo photo = ug7Var.k.action.photo;
                if (!photo.video_sizes.isEmpty()) {
                    boolean z3 = hwa.a;
                    if (fk6.e(2048)) {
                        TLRPC.VideoSize y = kj4.y(1000, photo.video_sizes);
                        if (ug7Var.z0 || q.c(4, y.size)) {
                            videoSize = y;
                        } else {
                            this.E0 = qy5.j(y, photo);
                            q.a(kj4.s(null, y), ug7Var, this);
                        }
                    }
                }
                if (videoSize != null) {
                    imageReceiver = imageReceiver2;
                    imageReceiver.Y(qy5.j(videoSize, photo), "g", qy5.f(tL_photoStrippedSize, ug7Var.n0), "50_50_b", ug7Var.I1, 0L, null, ug7Var, 1);
                } else {
                    imageReceiver = imageReceiver2;
                    imageReceiver.Y(qy5.f(x, ug7Var.n0), "150_150", qy5.f(tL_photoStrippedSize, ug7Var.n0), "50_50_b", ug7Var.I1, 0L, null, ug7Var, 1);
                }
            } else {
                imageReceiver = imageReceiver2;
                imageReceiver.f0(ld0Var);
            }
        }
        imageReceiver.u0(!PhotoViewer.P0(ug7Var), false);
    }

    @Override // hn1
    public final void w(CharSequence charSequence) {
        if (this.F0) {
            float f = cm.u;
            this.B0.h0((getLayoutWidth() - r4) / 2.0f, cm.M(19.0f) + getTextHeight(), f, f);
        }
    }

    @Override // zv3
    public final void F(boolean z) {
    }

    @Override // zv3
    public final void i(long j, long j2) {
    }

    @Override // zv3
    public final void n(long j, long j2) {
    }
}
