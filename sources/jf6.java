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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jf6 implements an5, qm5, ed, cn5, yg0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bg6 b;

    public /* synthetic */ jf6(bg6 bg6Var, byte b) {
        this.a = b;
        this.b = bg6Var;
    }

    @Override // an5
    public final boolean a(MotionEvent motionEvent, q35 q35Var) {
        MotionEvent motionEvent2;
        Location location;
        byte b = this.a;
        bg6 bg6Var = this.b;
        switch (b) {
            case 0:
                bg6Var.C0();
                if (bg6Var.K != 0.0f) {
                    motionEvent = MotionEvent.obtain(motionEvent);
                    motionEvent.offsetLocation(0.0f, (-bg6Var.K) / 2.0f);
                    motionEvent2 = motionEvent;
                } else {
                    motionEvent2 = null;
                }
                boolean booleanValue = q35Var.a(motionEvent).booleanValue();
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                return booleanValue;
            default:
                if (bg6Var.J0 == null && bg6Var.H0 == null) {
                    if (motionEvent.getAction() == 0) {
                        AnimatorSet animatorSet = bg6Var.s0;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        bg6Var.s0 = animatorSet2;
                        animatorSet2.setDuration(200L);
                        bg6Var.s0.playTogether(ObjectAnimator.ofFloat(bg6Var.U, (Property<View, Float>) View.TRANSLATION_Y, bg6Var.B0 - gl.M(10.0f)));
                        bg6Var.s0.start();
                    } else if (motionEvent.getAction() == 1) {
                        AnimatorSet animatorSet3 = bg6Var.s0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        bg6Var.K = 0.0f;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        bg6Var.s0 = animatorSet4;
                        animatorSet4.setDuration(200L);
                        bg6Var.s0.playTogether(ObjectAnimator.ofFloat(bg6Var.U, (Property<View, Float>) View.TRANSLATION_Y, bg6Var.B0));
                        bg6Var.s0.start();
                        bg6Var.Q.H();
                    }
                    if (motionEvent.getAction() == 2) {
                        if (!bg6Var.K0) {
                            ImageView imageView = bg6Var.a;
                            int i = ctb.lj;
                            aub.s(imageView, i, bg6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            bg6Var.a.setTag(Integer.valueOf(i));
                            bg6Var.K0 = true;
                        }
                        n35 n35Var = bg6Var.F;
                        if (n35Var != null && (location = bg6Var.A0) != null) {
                            location.setLatitude(((bn5) n35Var.d().b).a);
                            bg6Var.A0.setLongitude(((bn5) bg6Var.F.d().b).b);
                        }
                        bg6Var.Q.L(bg6Var.A0);
                    }
                }
                return q35Var.a(motionEvent).booleanValue();
        }
    }

    @Override // yg0
    public final void b() {
        bg6 bg6Var = this.b;
        bg6Var.w0 = false;
        bg6Var.N0();
    }

    @Override // cn5
    public final void c(int i) {
        View childAt;
        bg6 bg6Var = this.b;
        byte b = bg6Var.N0;
        if (i == 1) {
            bg6Var.q0 = -1L;
            if (bg6Var.r0) {
                bg6Var.r0 = false;
                bg6Var.Q0();
            }
            if (bg6Var.N) {
                return;
            }
            if ((b == 0 || b == 1) && bg6Var.R.getChildCount() > 0 && (childAt = bg6Var.R.getChildAt(0)) != null) {
                eu euVar = bg6Var.R;
                View G = euVar.G(childAt);
                yc9 U = G == null ? null : euVar.U(G);
                if (U == null || U.b() != 0) {
                    return;
                }
                int M = b == 0 ? 0 : gl.M(66.0f);
                int top = childAt.getTop();
                if (top < (-M)) {
                    m16 d = bg6Var.F.d();
                    bg6Var.I = ((q9f) a.j()).newCameraUpdateLatLngZoom((bn5) d.b, d.c);
                    bg6Var.R.A0(0, top + M, null);
                }
            }
        }
    }

    @Override // qm5
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        bg6 bg6Var = this.b;
        bg6Var.D0(location);
        bg6Var.getLocationController().n(location, bg6Var.l0);
        bg6Var.l0 = false;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        bg6 bg6Var = this.b;
        switch (b) {
            case 4:
                if (bg6Var.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        bg6Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception e) {
                        ae4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (bg6Var.getParentActivity() != null) {
                    try {
                        bg6Var.getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
        }
    }
}
