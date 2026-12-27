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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dp6 implements zv5, pv5, ve, bw5, gj0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vp6 b;

    public /* synthetic */ dp6(vp6 vp6Var, byte b) {
        this.a = b;
        this.b = vp6Var;
    }

    @Override // zv5
    public final boolean a(MotionEvent motionEvent, oc5 oc5Var) {
        MotionEvent motionEvent2;
        Location location;
        byte b = this.a;
        vp6 vp6Var = this.b;
        switch (b) {
            case 0:
                vp6Var.L0();
                if (vp6Var.N != 0.0f) {
                    motionEvent = MotionEvent.obtain(motionEvent);
                    motionEvent.offsetLocation(0.0f, (-vp6Var.N) / 2.0f);
                    motionEvent2 = motionEvent;
                } else {
                    motionEvent2 = null;
                }
                boolean booleanValue = oc5Var.a(motionEvent).booleanValue();
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                return booleanValue;
            default:
                if (vp6Var.M0 == null && vp6Var.K0 == null) {
                    if (motionEvent.getAction() == 0) {
                        AnimatorSet animatorSet = vp6Var.v0;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        vp6Var.v0 = animatorSet2;
                        animatorSet2.setDuration(200L);
                        vp6Var.v0.playTogether(ObjectAnimator.ofFloat(vp6Var.X, (Property<View, Float>) View.TRANSLATION_Y, vp6Var.E0 - an.M(10.0f)));
                        vp6Var.v0.start();
                    } else if (motionEvent.getAction() == 1) {
                        AnimatorSet animatorSet3 = vp6Var.v0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        vp6Var.N = 0.0f;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        vp6Var.v0 = animatorSet4;
                        animatorSet4.setDuration(200L);
                        vp6Var.v0.playTogether(ObjectAnimator.ofFloat(vp6Var.X, (Property<View, Float>) View.TRANSLATION_Y, vp6Var.E0));
                        vp6Var.v0.start();
                        vp6Var.T.H();
                    }
                    if (motionEvent.getAction() == 2) {
                        if (!vp6Var.N0) {
                            ImageView imageView = vp6Var.a;
                            int i = fqd.dj;
                            hrd.s(imageView, i, vp6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            vp6Var.a.setTag(Integer.valueOf(i));
                            vp6Var.N0 = true;
                        }
                        lc5 lc5Var = vp6Var.I;
                        if (lc5Var != null && (location = vp6Var.D0) != null) {
                            location.setLatitude(((aw5) lc5Var.d().b).a);
                            vp6Var.D0.setLongitude(((aw5) vp6Var.I.d().b).b);
                        }
                        vp6Var.T.L(vp6Var.D0);
                    }
                }
                return oc5Var.a(motionEvent).booleanValue();
        }
    }

    @Override // gj0
    public final void b() {
        vp6 vp6Var = this.b;
        vp6Var.z0 = false;
        vp6Var.W0();
    }

    @Override // bw5
    public final void c(int i) {
        View childAt;
        vp6 vp6Var = this.b;
        byte b = vp6Var.Q0;
        if (i == 1) {
            vp6Var.t0 = -1L;
            if (vp6Var.u0) {
                vp6Var.u0 = false;
                vp6Var.Z0();
            }
            if (vp6Var.Q) {
                return;
            }
            if ((b == 0 || b == 1) && vp6Var.U.getChildCount() > 0 && (childAt = vp6Var.U.getChildAt(0)) != null) {
                cw cwVar = vp6Var.U;
                View I = cwVar.I(childAt);
                qo9 W = I == null ? null : cwVar.W(I);
                if (W == null || W.b() != 0) {
                    return;
                }
                int M = b == 0 ? 0 : an.M(66.0f);
                int top = childAt.getTop();
                if (top < (-M)) {
                    l65 d = vp6Var.I.d();
                    vp6Var.L = ((jgg) a.j()).newCameraUpdateLatLngZoom((aw5) d.b, d.a);
                    vp6Var.U.C0(0, top + M, null);
                }
            }
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        vp6 vp6Var = this.b;
        switch (b) {
            case 4:
                if (vp6Var.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        vp6Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception e) {
                        lk4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (vp6Var.getParentActivity() != null) {
                    try {
                        vp6Var.getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
        }
    }

    @Override // pv5
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        vp6 vp6Var = this.b;
        vp6Var.M0(location);
        vp6Var.getLocationController().n(location, vp6Var.o0);
        vp6Var.o0 = false;
    }
}
