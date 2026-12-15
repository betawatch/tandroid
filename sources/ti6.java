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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ti6 implements gq5, wp5, vd, iq5, xh0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj6 b;

    public /* synthetic */ ti6(lj6 lj6Var, byte b) {
        this.a = b;
        this.b = lj6Var;
    }

    @Override // gq5
    public final boolean a(MotionEvent motionEvent, t65 t65Var) {
        MotionEvent motionEvent2;
        Location location;
        byte b = this.a;
        lj6 lj6Var = this.b;
        switch (b) {
            case 0:
                lj6Var.E0();
                if (lj6Var.K != 0.0f) {
                    motionEvent = MotionEvent.obtain(motionEvent);
                    motionEvent.offsetLocation(0.0f, (-lj6Var.K) / 2.0f);
                    motionEvent2 = motionEvent;
                } else {
                    motionEvent2 = null;
                }
                boolean booleanValue = t65Var.a(motionEvent).booleanValue();
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                return booleanValue;
            default:
                if (lj6Var.J0 == null && lj6Var.H0 == null) {
                    if (motionEvent.getAction() == 0) {
                        AnimatorSet animatorSet = lj6Var.s0;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        lj6Var.s0 = animatorSet2;
                        animatorSet2.setDuration(200L);
                        lj6Var.s0.playTogether(ObjectAnimator.ofFloat(lj6Var.U, (Property<View, Float>) View.TRANSLATION_Y, lj6Var.B0 - bm.M(10.0f)));
                        lj6Var.s0.start();
                    } else if (motionEvent.getAction() == 1) {
                        AnimatorSet animatorSet3 = lj6Var.s0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        lj6Var.K = 0.0f;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        lj6Var.s0 = animatorSet4;
                        animatorSet4.setDuration(200L);
                        lj6Var.s0.playTogether(ObjectAnimator.ofFloat(lj6Var.U, (Property<View, Float>) View.TRANSLATION_Y, lj6Var.B0));
                        lj6Var.s0.start();
                        lj6Var.Q.H();
                    }
                    if (motionEvent.getAction() == 2) {
                        if (!lj6Var.K0) {
                            ImageView imageView = lj6Var.a;
                            int i = vxb.dj;
                            xyb.s(imageView, i, lj6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            lj6Var.a.setTag(Integer.valueOf(i));
                            lj6Var.K0 = true;
                        }
                        q65 q65Var = lj6Var.F;
                        if (q65Var != null && (location = lj6Var.A0) != null) {
                            location.setLatitude(((hq5) q65Var.d().b).a);
                            lj6Var.A0.setLongitude(((hq5) lj6Var.F.d().b).b);
                        }
                        lj6Var.Q.L(lj6Var.A0);
                    }
                }
                return t65Var.a(motionEvent).booleanValue();
        }
    }

    @Override // xh0
    public final void b() {
        lj6 lj6Var = this.b;
        lj6Var.w0 = false;
        lj6Var.P0();
    }

    @Override // iq5
    public final void c(int i) {
        View childAt;
        lj6 lj6Var = this.b;
        byte b = lj6Var.N0;
        if (i == 1) {
            lj6Var.q0 = -1L;
            if (lj6Var.r0) {
                lj6Var.r0 = false;
                lj6Var.S0();
            }
            if (lj6Var.N) {
                return;
            }
            if ((b == 0 || b == 1) && lj6Var.R.getChildCount() > 0 && (childAt = lj6Var.R.getChildAt(0)) != null) {
                cv cvVar = lj6Var.R;
                View H = cvVar.H(childAt);
                bh9 V = H == null ? null : cvVar.V(H);
                if (V == null || V.b() != 0) {
                    return;
                }
                int M = b == 0 ? 0 : bm.M(66.0f);
                int top = childAt.getTop();
                if (top < (-M)) {
                    f15 d = lj6Var.F.d();
                    lj6Var.I = ((oef) a.j()).newCameraUpdateLatLngZoom((hq5) d.b, d.a);
                    lj6Var.R.B0(0, top + M, null);
                }
            }
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        lj6 lj6Var = this.b;
        switch (b) {
            case 4:
                if (lj6Var.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        lj6Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (lj6Var.getParentActivity() != null) {
                    try {
                        lj6Var.getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
        }
    }

    @Override // wp5
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        lj6 lj6Var = this.b;
        lj6Var.F0(location);
        lj6Var.getLocationController().n(location, lj6Var.l0);
        lj6Var.l0 = false;
    }
}
