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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class be6 implements kl5, al5, te, ml5, gi0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe6 b;

    public /* synthetic */ be6(qe6 qe6Var, byte b) {
        this.a = b;
        this.b = qe6Var;
    }

    @Override // kl5
    public final boolean a(MotionEvent motionEvent, w35 w35Var) {
        MotionEvent motionEvent2;
        Location location;
        byte b = this.a;
        qe6 qe6Var = this.b;
        switch (b) {
            case 0:
                qe6Var.L0();
                if (qe6Var.N != 0.0f) {
                    motionEvent = MotionEvent.obtain(motionEvent);
                    motionEvent.offsetLocation(0.0f, (-qe6Var.N) / 2.0f);
                    motionEvent2 = motionEvent;
                } else {
                    motionEvent2 = null;
                }
                boolean booleanValue = w35Var.a(motionEvent).booleanValue();
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                return booleanValue;
            default:
                if (qe6Var.M0 == null && qe6Var.K0 == null) {
                    if (motionEvent.getAction() == 0) {
                        AnimatorSet animatorSet = qe6Var.v0;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        qe6Var.v0 = animatorSet2;
                        animatorSet2.setDuration(200L);
                        qe6Var.v0.playTogether(ObjectAnimator.ofFloat(qe6Var.X, (Property<View, Float>) View.TRANSLATION_Y, qe6Var.E0 - pm.M(10.0f)));
                        qe6Var.v0.start();
                    } else if (motionEvent.getAction() == 1) {
                        AnimatorSet animatorSet3 = qe6Var.v0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        qe6Var.N = 0.0f;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        qe6Var.v0 = animatorSet4;
                        animatorSet4.setDuration(200L);
                        qe6Var.v0.playTogether(ObjectAnimator.ofFloat(qe6Var.X, (Property<View, Float>) View.TRANSLATION_Y, qe6Var.E0));
                        qe6Var.v0.start();
                        qe6Var.T.H();
                    }
                    if (motionEvent.getAction() == 2) {
                        if (!qe6Var.N0) {
                            ImageView imageView = qe6Var.a;
                            int i = eve.dj;
                            fwe.s(imageView, i, qe6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            qe6Var.a.setTag(Integer.valueOf(i));
                            qe6Var.N0 = true;
                        }
                        t35 t35Var = qe6Var.I;
                        if (t35Var != null && (location = qe6Var.D0) != null) {
                            location.setLatitude(((ll5) t35Var.d().b).a);
                            qe6Var.D0.setLongitude(((ll5) qe6Var.I.d().b).b);
                        }
                        qe6Var.T.L(qe6Var.D0);
                    }
                }
                return w35Var.a(motionEvent).booleanValue();
        }
    }

    @Override // gi0
    public final void b() {
        qe6 qe6Var = this.b;
        qe6Var.z0 = false;
        qe6Var.W0();
    }

    @Override // ml5
    public final void c(int i) {
        View childAt;
        qe6 qe6Var = this.b;
        byte b = qe6Var.Q0;
        if (i == 1) {
            qe6Var.t0 = -1L;
            if (qe6Var.u0) {
                qe6Var.u0 = false;
                qe6Var.Z0();
            }
            if (qe6Var.Q) {
                return;
            }
            if ((b == 0 || b == 1) && qe6Var.U.getChildCount() > 0 && (childAt = qe6Var.U.getChildAt(0)) != null) {
                pv pvVar = qe6Var.U;
                View I = pvVar.I(childAt);
                z89 W = I == null ? null : pvVar.W(I);
                if (W == null || W.b() != 0) {
                    return;
                }
                int M = b == 0 ? 0 : pm.M(66.0f);
                int top = childAt.getTop();
                if (top < (-M)) {
                    by4 d = qe6Var.I.d();
                    qe6Var.L = ((qii) a.j()).newCameraUpdateLatLngZoom((ll5) d.b, d.a);
                    qe6Var.U.C0(0, top + M, null);
                }
            }
        }
    }

    @Override // al5
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        qe6 qe6Var = this.b;
        qe6Var.M0(location);
        qe6Var.getLocationController().n(location, qe6Var.o0);
        qe6Var.o0 = false;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        qe6 qe6Var = this.b;
        switch (b) {
            case 4:
                if (qe6Var.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        qe6Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception e) {
                        xc4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (qe6Var.getParentActivity() != null) {
                    try {
                        qe6Var.getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
        }
    }
}
