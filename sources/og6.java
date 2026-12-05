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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class og6 implements co5, sn5, nd, eo5, mh0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gh6 b;

    public /* synthetic */ og6(gh6 gh6Var, byte b) {
        this.a = b;
        this.b = gh6Var;
    }

    @Override // co5
    public final boolean a(MotionEvent motionEvent, t45 t45Var) {
        MotionEvent motionEvent2;
        Location location;
        byte b = this.a;
        gh6 gh6Var = this.b;
        switch (b) {
            case 0:
                gh6Var.D0();
                if (gh6Var.K != 0.0f) {
                    motionEvent = MotionEvent.obtain(motionEvent);
                    motionEvent.offsetLocation(0.0f, (-gh6Var.K) / 2.0f);
                    motionEvent2 = motionEvent;
                } else {
                    motionEvent2 = null;
                }
                boolean booleanValue = t45Var.a(motionEvent).booleanValue();
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                return booleanValue;
            default:
                if (gh6Var.J0 == null && gh6Var.H0 == null) {
                    if (motionEvent.getAction() == 0) {
                        AnimatorSet animatorSet = gh6Var.s0;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        gh6Var.s0 = animatorSet2;
                        animatorSet2.setDuration(200L);
                        gh6Var.s0.playTogether(ObjectAnimator.ofFloat(gh6Var.U, (Property<View, Float>) View.TRANSLATION_Y, gh6Var.B0 - pl.M(10.0f)));
                        gh6Var.s0.start();
                    } else if (motionEvent.getAction() == 1) {
                        AnimatorSet animatorSet3 = gh6Var.s0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        gh6Var.K = 0.0f;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        gh6Var.s0 = animatorSet4;
                        animatorSet4.setDuration(200L);
                        gh6Var.s0.playTogether(ObjectAnimator.ofFloat(gh6Var.U, (Property<View, Float>) View.TRANSLATION_Y, gh6Var.B0));
                        gh6Var.s0.start();
                        gh6Var.Q.H();
                    }
                    if (motionEvent.getAction() == 2) {
                        if (!gh6Var.K0) {
                            ImageView imageView = gh6Var.a;
                            int i = lvb.lj;
                            jwb.s(imageView, i, gh6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            gh6Var.a.setTag(Integer.valueOf(i));
                            gh6Var.K0 = true;
                        }
                        q45 q45Var = gh6Var.F;
                        if (q45Var != null && (location = gh6Var.A0) != null) {
                            location.setLatitude(((do5) q45Var.d().b).a);
                            gh6Var.A0.setLongitude(((do5) gh6Var.F.d().b).b);
                        }
                        gh6Var.Q.L(gh6Var.A0);
                    }
                }
                return t45Var.a(motionEvent).booleanValue();
        }
    }

    @Override // mh0
    public final void b() {
        gh6 gh6Var = this.b;
        gh6Var.w0 = false;
        gh6Var.O0();
    }

    @Override // eo5
    public final void c(int i) {
        View childAt;
        gh6 gh6Var = this.b;
        byte b = gh6Var.N0;
        if (i == 1) {
            gh6Var.q0 = -1L;
            if (gh6Var.r0) {
                gh6Var.r0 = false;
                gh6Var.R0();
            }
            if (gh6Var.N) {
                return;
            }
            if ((b == 0 || b == 1) && gh6Var.R.getChildCount() > 0 && (childAt = gh6Var.R.getChildAt(0)) != null) {
                su suVar = gh6Var.R;
                View G = suVar.G(childAt);
                ue9 U = G == null ? null : suVar.U(G);
                if (U == null || U.b() != 0) {
                    return;
                }
                int M = b == 0 ? 0 : pl.M(66.0f);
                int top = childAt.getTop();
                if (top < (-M)) {
                    q26 d = gh6Var.F.d();
                    gh6Var.I = ((fcf) a.j()).newCameraUpdateLatLngZoom((do5) d.b, d.c);
                    gh6Var.R.A0(0, top + M, null);
                }
            }
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        gh6 gh6Var = this.b;
        switch (b) {
            case 4:
                if (gh6Var.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        gh6Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception e) {
                        ef4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (gh6Var.getParentActivity() != null) {
                    try {
                        gh6Var.getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
        }
    }

    @Override // sn5
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        gh6 gh6Var = this.b;
        gh6Var.E0(location);
        gh6Var.getLocationController().n(location, gh6Var.l0);
        gh6Var.l0 = false;
    }
}
