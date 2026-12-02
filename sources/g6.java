// default package

import android.app.Activity;
import android.graphics.drawable.AnimationDrawable;
import android.os.Message;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.mediarouter.app.MediaRouteExpandCollapseButton;
import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class g6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener;
        bz6 bz6Var;
        bz6 bz6Var2;
        bz6 bz6Var3;
        Message message2 = null;
        message2 = null;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((f9) this.b).b();
                break;
            case 1:
                sc scVar = (sc) this.b;
                if (view == scVar.i && (message = scVar.k) != null) {
                    message2 = Message.obtain(message);
                }
                if (message2 != null) {
                    message2.sendToTarget();
                }
                scVar.z.obtainMessage(1, scVar.b).sendToTarget();
                break;
            case 2:
                u81 u81Var = (u81) this.b;
                x81 x81Var = u81Var.y;
                if (u81Var.n != null && x81Var.H) {
                    int i2 = -1;
                    int i3 = -1;
                    while (b < u81Var.d) {
                        v81 v81Var = (v81) u81Var.n.get(b, null);
                        if (v81Var != null) {
                            if (i2 == -1) {
                                i2 = v81Var.h;
                            }
                            i3 = v81Var.h;
                        }
                        b++;
                    }
                    if (i2 >= 0 && i3 >= 0) {
                        x81Var.Q = i2;
                        x81Var.R = i3;
                        x81Var.C0();
                        x81Var.t0();
                        break;
                    }
                }
                break;
            case 3:
                h31.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                break;
            case 4:
                rf2 rf2Var = (rf2) this.b;
                ov1 ov1Var = rf2Var.q1;
                j22 j22Var = new j22(ov1Var.getParentActivity(), ov1Var, false, false, false, ov1Var.getResourceProvider());
                rf2Var.N1 = j22Var;
                j22Var.Y0(ue6.M0(2131752096, null));
                j22 j22Var2 = rf2Var.N1;
                j22Var2.d3 = new kf2(rf2Var);
                j22Var2.X0(1, false);
                rf2Var.N1.v0();
                rf2Var.N1.p1.getClass();
                ChatAttachAlertPhotoLayout.x0();
                rf2Var.N1.show();
                rf2Var.O1 = new rt(rf2Var, rf2Var.getContext());
                hn hnVar = new hn(rf2Var.getContext(), true, true, true);
                rf2Var.P1 = hnVar;
                hnVar.setTextSize(gl.M(14.0f));
                rf2Var.P1.setText(ue6.M0(2131745252, null));
                rf2Var.P1.setGravity(17);
                hn hnVar2 = rf2Var.P1;
                int i4 = etb.Fi;
                cub.U(hnVar2, i4, rf2Var.H0);
                rf2Var.O1.addView(rf2Var.P1, vxe.e(-1, -2, 17));
                rt rtVar = rf2Var.O1;
                int M = gl.M(0.0f);
                int i5 = etb.d6;
                int v0 = etb.v0(i5, rf2Var.H0);
                int o = yn2.o(etb.v0(i4, rf2Var.H0), 76);
                cub.R(rtVar, etb.i0(M, M, M, M, v0, o, o), cub.M(i5), cub.g(i4, 76), rf2Var.H0);
                rf2Var.O1.setOnClickListener(new cf2(rf2Var, b));
                rf2Var.N1.y2.addView(rf2Var.O1, vxe.e(-1, -2, 80));
                break;
            case 5:
                boolean[] zArr = new boolean[1];
                w24 w24Var = (w24) this.b;
                w34 w34Var = w24Var.G;
                sed sedVar = new sed(w34Var.getContext(), null);
                LinearLayout linearLayout = new LinearLayout(w34Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(gl.M(21.0f), 0, gl.M(21.0f), 0);
                ImageView imageView = new ImageView(w34Var.getContext());
                imageView.setImageResource(R.drawable.smiles_info);
                linearLayout.addView(imageView, vxe.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(w34Var.getContext());
                nf4.v(15.0f, 2131751121, 1, textView, null);
                cub.X(textView, etb.n5, w34Var.a2);
                textView.setGravity(ue6.a0 ? 5 : 3);
                textView.setTypeface(gl.o());
                linearLayout.addView(textView, vxe.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(w34Var.getContext());
                textView2.setText(gl.T2(ue6.M0(2131751120, null)));
                textView2.setTextSize(1, 15.0f);
                cub.X(textView2, etb.j5, w34Var.a2);
                textView2.setGravity(ue6.a0 ? 5 : 3);
                linearLayout.addView(textView2, vxe.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(w34Var.getContext());
                Object obj = w24Var.x;
                if (obj == null) {
                    obj = w34Var.X0;
                }
                textView3.setText(ue6.a0("EmojiSuggestionsUrl", null, 2131751119, obj));
                textView3.setTextSize(1, 15.0f);
                cub.X(textView3, etb.k5, w34Var.a2);
                textView3.setGravity(ue6.a0 ? 5 : 3);
                linearLayout.addView(textView3, vxe.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new t24(this, zArr, sedVar));
                ((yx0) sedVar.a).N = linearLayout;
                sedVar.W0();
                break;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((io4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    break;
                }
                break;
            case 7:
                zf5 zf5Var = (zf5) view;
                boolean z = zf5Var.E;
                mw5 mw5Var = (mw5) this.b;
                if (z) {
                    mw5Var.Z1 = null;
                    mw5Var.V1.l(zf5Var.getUid());
                    mw5Var.K1.b(zf5Var);
                    mw5Var.I0(true);
                    gl.W3(mw5Var.j1);
                    break;
                } else {
                    zf5 zf5Var2 = mw5Var.Z1;
                    if (zf5Var2 != null) {
                        zf5Var2.a();
                    }
                    mw5Var.Z1 = zf5Var;
                    zf5Var.b();
                    break;
                }
            case 8:
                ((l86) this.b).e.callOnClick();
                break;
            case 9:
                ((oy6) this.b).dismiss();
                break;
            case 10:
                ry6 ry6Var = (ry6) this.b;
                zy6 zy6Var = ry6Var.y;
                if (zy6Var.N != null) {
                    zy6Var.I.removeMessages(2);
                }
                zy6Var.N = ry6Var.v;
                boolean isActivated = view.isActivated();
                boolean z2 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) zy6Var.O.get(ry6Var.v.c);
                    i = num == null ? 1 : Math.max(1, num.intValue());
                }
                ry6Var.u(z2);
                ry6Var.x.setProgress(i);
                ry6Var.v.j(i);
                zy6Var.I.sendEmptyMessageDelayed(2, 500L);
                break;
            case 11:
                sy6 sy6Var = (sy6) this.b;
                oz6 oz6Var = sy6Var.B.x.f;
                mz6 mz6Var = sy6Var.A;
                oz6Var.getClass();
                if (mz6Var != null) {
                    oz6.b();
                    p25 c = oz6.c();
                    if (c.e instanceof cz6) {
                        sq3 b2 = c.d.b(mz6Var);
                        if (b2 == null || (bz6Var = (bz6) b2.a) == null || !bz6Var.e) {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        } else {
                            ((cz6) c.e).o(Collections.singletonList(mz6Var.b));
                        }
                        sy6Var.w.setVisibility(4);
                        sy6Var.x.setVisibility(0);
                        break;
                    } else {
                        rmb.g("There is no currently selected dynamic group route.");
                        break;
                    }
                } else {
                    u5d.j("route must not be null");
                    break;
                }
                break;
            case 12:
                wy6 wy6Var = (wy6) this.b;
                boolean v = wy6Var.v(wy6Var.v);
                boolean z3 = !v;
                boolean e = wy6Var.v.e();
                xy6 xy6Var = wy6Var.I;
                if (!v) {
                    oz6 oz6Var2 = xy6Var.x.f;
                    mz6 mz6Var2 = wy6Var.v;
                    oz6Var2.getClass();
                    if (mz6Var2 == null) {
                        u5d.j("route must not be null");
                        break;
                    } else {
                        oz6.b();
                        p25 c2 = oz6.c();
                        if (!(c2.e instanceof cz6)) {
                            rmb.g("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            sq3 b3 = c2.d.b(mz6Var2);
                            if (DesugarCollections.unmodifiableList(c2.d.v).contains(mz6Var2) || b3 == null || (bz6Var3 = (bz6) b3.a) == null || !bz6Var3.d) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + mz6Var2);
                            } else {
                                ((cz6) c2.e).m(mz6Var2.b);
                            }
                        }
                    }
                } else {
                    oz6 oz6Var3 = xy6Var.x.f;
                    mz6 mz6Var3 = wy6Var.v;
                    oz6Var3.getClass();
                    if (mz6Var3 == null) {
                        u5d.j("route must not be null");
                        break;
                    } else {
                        oz6.b();
                        p25 c3 = oz6.c();
                        if (!(c3.e instanceof cz6)) {
                            rmb.g("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            sq3 b4 = c3.d.b(mz6Var3);
                            if (!DesugarCollections.unmodifiableList(c3.d.v).contains(mz6Var3) || b4 == null || ((bz6Var2 = (bz6) b4.a) != null && !bz6Var2.c)) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + mz6Var3);
                            } else if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                            } else {
                                ((cz6) c3.e).n(mz6Var3.b);
                            }
                        }
                    }
                }
                wy6Var.w(z3, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(xy6Var.x.r.v);
                    for (mz6 mz6Var4 : DesugarCollections.unmodifiableList(wy6Var.v.v)) {
                        if (unmodifiableList.contains(mz6Var4) != z3) {
                            ry6 ry6Var2 = (ry6) xy6Var.x.M.get(mz6Var4.c);
                            if (ry6Var2 instanceof wy6) {
                                ((wy6) ry6Var2).w(z3, true);
                            }
                        }
                    }
                }
                zy6 zy6Var2 = xy6Var.x;
                mz6 mz6Var5 = wy6Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(zy6Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (mz6Var5.e()) {
                    Iterator it = DesugarCollections.unmodifiableList(mz6Var5.v).iterator();
                    while (it.hasNext()) {
                        if (unmodifiableList2.contains((mz6) it.next()) != z3) {
                            max += !v ? 1 : -1;
                        }
                    }
                } else {
                    max += v ? -1 : 1;
                }
                boolean z4 = zy6Var2.j0 && DesugarCollections.unmodifiableList(zy6Var2.r.v).size() > 1;
                boolean z5 = zy6Var2.j0 && max >= 2;
                if (z4 != z5) {
                    zc9 L = zy6Var2.J.L(0);
                    if (L instanceof ty6) {
                        ty6 ty6Var = (ty6) L;
                        xy6Var.D(z5 ? ty6Var.A : 0, ty6Var.a);
                        break;
                    }
                }
                break;
            case 13:
                MediaRouteExpandCollapseButton mediaRouteExpandCollapseButton = (MediaRouteExpandCollapseButton) this.b;
                AnimationDrawable animationDrawable = mediaRouteExpandCollapseButton.e;
                AnimationDrawable animationDrawable2 = mediaRouteExpandCollapseButton.d;
                boolean z6 = mediaRouteExpandCollapseButton.n;
                mediaRouteExpandCollapseButton.n = !z6;
                if (z6) {
                    mediaRouteExpandCollapseButton.setImageDrawable(animationDrawable);
                    animationDrawable.start();
                    mediaRouteExpandCollapseButton.setContentDescription(mediaRouteExpandCollapseButton.f);
                } else {
                    mediaRouteExpandCollapseButton.setImageDrawable(animationDrawable2);
                    animationDrawable2.start();
                    mediaRouteExpandCollapseButton.setContentDescription(mediaRouteExpandCollapseButton.h);
                }
                View.OnClickListener onClickListener = mediaRouteExpandCollapseButton.r;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 14:
                if (((wfa) this.b).a.getImageReceiver().y() != null && !((wfa) this.b).a.getImageReceiver().y().l0) {
                    ((wfa) this.b).a.getImageReceiver().y().I(0, false, false);
                    ((wfa) this.b).a.getImageReceiver().y().C(false);
                    break;
                }
                break;
            case 15:
                y01.u((Activity) this.b, ue6.M0(2131744899, null));
                break;
            case 16:
                l2c l2cVar = ((Toolbar) this.b).f0;
                n57 n57Var = l2cVar != null ? l2cVar.b : null;
                if (n57Var != null) {
                    n57Var.collapseActionView();
                    break;
                }
                break;
            default:
                ((y4c) this.b).L0(true);
                break;
        }
    }
}
