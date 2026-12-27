// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.location.Location;
import android.net.Uri;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp6 implements bw5, rv5, ve, dw5, gj0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xp6 b;

    public /* synthetic */ fp6(xp6 xp6Var, byte b) {
        this.a = b;
        this.b = xp6Var;
    }

    @Override // bw5
    public final boolean a(MotionEvent motionEvent, pc5 pc5Var) {
        MotionEvent motionEvent2;
        Location location;
        byte b = this.a;
        xp6 xp6Var = this.b;
        switch (b) {
            case 0:
                xp6Var.L0();
                if (xp6Var.N != 0.0f) {
                    motionEvent = MotionEvent.obtain(motionEvent);
                    motionEvent.offsetLocation(0.0f, (-xp6Var.N) / 2.0f);
                    motionEvent2 = motionEvent;
                } else {
                    motionEvent2 = null;
                }
                boolean booleanValue = pc5Var.a(motionEvent).booleanValue();
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                return booleanValue;
            default:
                if (xp6Var.M0 == null && xp6Var.K0 == null) {
                    if (motionEvent.getAction() == 0) {
                        AnimatorSet animatorSet = xp6Var.v0;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        xp6Var.v0 = animatorSet2;
                        animatorSet2.setDuration(200L);
                        xp6Var.v0.playTogether(ObjectAnimator.ofFloat(xp6Var.X, (Property<View, Float>) View.TRANSLATION_Y, xp6Var.E0 - an.M(10.0f)));
                        xp6Var.v0.start();
                    } else if (motionEvent.getAction() == 1) {
                        AnimatorSet animatorSet3 = xp6Var.v0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        xp6Var.N = 0.0f;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        xp6Var.v0 = animatorSet4;
                        animatorSet4.setDuration(200L);
                        xp6Var.v0.playTogether(ObjectAnimator.ofFloat(xp6Var.X, (Property<View, Float>) View.TRANSLATION_Y, xp6Var.E0));
                        xp6Var.v0.start();
                        xp6Var.T.H();
                    }
                    if (motionEvent.getAction() == 2) {
                        if (!xp6Var.N0) {
                            ImageView imageView = xp6Var.a;
                            int i = ord.dj;
                            qsd.s(imageView, i, xp6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            xp6Var.a.setTag(Integer.valueOf(i));
                            xp6Var.N0 = true;
                        }
                        mc5 mc5Var = xp6Var.I;
                        if (mc5Var != null && (location = xp6Var.D0) != null) {
                            location.setLatitude(((cw5) mc5Var.d().b).a);
                            xp6Var.D0.setLongitude(((cw5) xp6Var.I.d().b).b);
                        }
                        xp6Var.T.L(xp6Var.D0);
                    }
                }
                return pc5Var.a(motionEvent).booleanValue();
        }
    }

    @Override // gj0
    public final void b() {
        xp6 xp6Var = this.b;
        xp6Var.z0 = false;
        xp6Var.W0();
    }

    @Override // dw5
    public final void c(int i) {
        View childAt;
        xp6 xp6Var = this.b;
        byte b = xp6Var.Q0;
        if (i == 1) {
            xp6Var.t0 = -1L;
            if (xp6Var.u0) {
                xp6Var.u0 = false;
                xp6Var.Z0();
            }
            if (xp6Var.Q) {
                return;
            }
            if ((b == 0 || b == 1) && xp6Var.U.getChildCount() > 0 && (childAt = xp6Var.U.getChildAt(0)) != null) {
                cw cwVar = xp6Var.U;
                View I = cwVar.I(childAt);
                pp9 W = I == null ? null : cwVar.W(I);
                if (W == null || W.b() != 0) {
                    return;
                }
                int M = b == 0 ? 0 : an.M(66.0f);
                int top = childAt.getTop();
                if (top < (-M)) {
                    m65 d = xp6Var.I.d();
                    xp6Var.L = ((yhg) a.j()).newCameraUpdateLatLngZoom((cw5) d.b, d.a);
                    xp6Var.U.C0(0, top + M, null);
                }
            }
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        xp6 xp6Var = this.b;
        switch (b) {
            case 4:
                if (xp6Var.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        xp6Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception e) {
                        mk4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (xp6Var.getParentActivity() != null) {
                    try {
                        xp6Var.getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
        }
    }

    @Override // rv5
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        xp6 xp6Var = this.b;
        xp6Var.M0(location);
        xp6Var.getLocationController().n(location, xp6Var.o0);
        xp6Var.o0 = false;
    }
}
