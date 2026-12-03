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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cg6 implements tn5, jn5, md, vn5, lh0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ug6 b;

    public /* synthetic */ cg6(ug6 ug6Var, byte b) {
        this.a = b;
        this.b = ug6Var;
    }

    @Override // tn5
    public final boolean a(MotionEvent motionEvent, j45 j45Var) {
        MotionEvent motionEvent2;
        Location location;
        byte b = this.a;
        ug6 ug6Var = this.b;
        switch (b) {
            case 0:
                ug6Var.D0();
                if (ug6Var.K != 0.0f) {
                    motionEvent = MotionEvent.obtain(motionEvent);
                    motionEvent.offsetLocation(0.0f, (-ug6Var.K) / 2.0f);
                    motionEvent2 = motionEvent;
                } else {
                    motionEvent2 = null;
                }
                boolean booleanValue = j45Var.a(motionEvent).booleanValue();
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                return booleanValue;
            default:
                if (ug6Var.J0 == null && ug6Var.H0 == null) {
                    if (motionEvent.getAction() == 0) {
                        AnimatorSet animatorSet = ug6Var.s0;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        ug6Var.s0 = animatorSet2;
                        animatorSet2.setDuration(200L);
                        ug6Var.s0.playTogether(ObjectAnimator.ofFloat(ug6Var.U, (Property<View, Float>) View.TRANSLATION_Y, ug6Var.B0 - ol.M(10.0f)));
                        ug6Var.s0.start();
                    } else if (motionEvent.getAction() == 1) {
                        AnimatorSet animatorSet3 = ug6Var.s0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        ug6Var.K = 0.0f;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        ug6Var.s0 = animatorSet4;
                        animatorSet4.setDuration(200L);
                        ug6Var.s0.playTogether(ObjectAnimator.ofFloat(ug6Var.U, (Property<View, Float>) View.TRANSLATION_Y, ug6Var.B0));
                        ug6Var.s0.start();
                        ug6Var.Q.H();
                    }
                    if (motionEvent.getAction() == 2) {
                        if (!ug6Var.K0) {
                            ImageView imageView = ug6Var.a;
                            int i = wtb.lj;
                            uub.s(imageView, i, ug6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            ug6Var.a.setTag(Integer.valueOf(i));
                            ug6Var.K0 = true;
                        }
                        g45 g45Var = ug6Var.F;
                        if (g45Var != null && (location = ug6Var.A0) != null) {
                            location.setLatitude(((un5) g45Var.d().b).a);
                            ug6Var.A0.setLongitude(((un5) ug6Var.F.d().b).b);
                        }
                        ug6Var.Q.L(ug6Var.A0);
                    }
                }
                return j45Var.a(motionEvent).booleanValue();
        }
    }

    @Override // lh0
    public final void b() {
        ug6 ug6Var = this.b;
        ug6Var.w0 = false;
        ug6Var.O0();
    }

    @Override // vn5
    public final void c(int i) {
        View childAt;
        ug6 ug6Var = this.b;
        byte b = ug6Var.N0;
        if (i == 1) {
            ug6Var.q0 = -1L;
            if (ug6Var.r0) {
                ug6Var.r0 = false;
                ug6Var.R0();
            }
            if (ug6Var.N) {
                return;
            }
            if ((b == 0 || b == 1) && ug6Var.R.getChildCount() > 0 && (childAt = ug6Var.R.getChildAt(0)) != null) {
                ru ruVar = ug6Var.R;
                View G = ruVar.G(childAt);
                od9 U = G == null ? null : ruVar.U(G);
                if (U == null || U.b() != 0) {
                    return;
                }
                int M = b == 0 ? 0 : ol.M(66.0f);
                int top = childAt.getTop();
                if (top < (-M)) {
                    f26 d = ug6Var.F.d();
                    ug6Var.I = ((qaf) a.j()).newCameraUpdateLatLngZoom((un5) d.b, d.c);
                    ug6Var.R.A0(0, top + M, null);
                }
            }
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        ug6 ug6Var = this.b;
        switch (b) {
            case 4:
                if (ug6Var.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        ug6Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception e) {
                        ue4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (ug6Var.getParentActivity() != null) {
                    try {
                        ug6Var.getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
        }
    }

    @Override // jn5
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ug6 ug6Var = this.b;
        ug6Var.E0(location);
        ug6Var.getLocationController().n(location, ug6Var.l0);
        ug6Var.l0 = false;
    }
}
