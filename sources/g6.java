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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
        vz6 vz6Var;
        vz6 vz6Var2;
        vz6 vz6Var3;
        Message message2 = null;
        message2 = null;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((f9) this.b).b();
                break;
            case 1:
                bd bdVar = (bd) this.b;
                if (view == bdVar.i && (message = bdVar.k) != null) {
                    message2 = Message.obtain(message);
                }
                if (message2 != null) {
                    message2.sendToTarget();
                }
                bdVar.z.obtainMessage(1, bdVar.b).sendToTarget();
                break;
            case 2:
                h91 h91Var = (h91) this.b;
                k91 k91Var = h91Var.y;
                if (h91Var.n != null && k91Var.H) {
                    int i2 = -1;
                    int i3 = -1;
                    while (b < h91Var.d) {
                        i91 i91Var = (i91) h91Var.n.get(b, null);
                        if (i91Var != null) {
                            if (i2 == -1) {
                                i2 = i91Var.h;
                            }
                            i3 = i91Var.h;
                        }
                        b++;
                    }
                    if (i2 >= 0 && i3 >= 0) {
                        k91Var.Q = i2;
                        k91Var.R = i3;
                        k91Var.C0();
                        k91Var.t0();
                        break;
                    }
                }
                break;
            case 3:
                u31.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                break;
            case 4:
                fg2 fg2Var = (fg2) this.b;
                cw1 cw1Var = fg2Var.q1;
                x22 x22Var = new x22(cw1Var.getParentActivity(), cw1Var, false, false, false, cw1Var.getResourceProvider());
                fg2Var.N1 = x22Var;
                x22Var.Y0(qf6.M0(2131752096, null));
                x22 x22Var2 = fg2Var.N1;
                x22Var2.d3 = new yf2(fg2Var);
                x22Var2.X0(1, false);
                fg2Var.N1.v0();
                fg2Var.N1.p1.getClass();
                ChatAttachAlertPhotoLayout.x0();
                fg2Var.N1.show();
                fg2Var.O1 = new fu(fg2Var, fg2Var.getContext());
                vn vnVar = new vn(fg2Var.getContext(), true, true, true);
                fg2Var.P1 = vnVar;
                vnVar.setTextSize(pl.M(14.0f));
                fg2Var.P1.setText(qf6.M0(2131745250, null));
                fg2Var.P1.setGravity(17);
                vn vnVar2 = fg2Var.P1;
                int i4 = wtb.Fi;
                uub.U(vnVar2, i4, fg2Var.H0);
                fg2Var.O1.addView(fg2Var.P1, sye.e(-1, -2, 17));
                fu fuVar = fg2Var.O1;
                int M = pl.M(0.0f);
                int i5 = wtb.d6;
                int v0 = wtb.v0(i5, fg2Var.H0);
                int o = mo2.o(wtb.v0(i4, fg2Var.H0), 76);
                uub.R(fuVar, wtb.i0(M, M, M, M, v0, o, o), uub.M(i5), uub.g(i4, 76), fg2Var.H0);
                fg2Var.O1.setOnClickListener(new qf2(fg2Var, b));
                fg2Var.N1.y2.addView(fg2Var.O1, sye.e(-1, -2, 80));
                break;
            case 5:
                boolean[] zArr = new boolean[1];
                s34 s34Var = (s34) this.b;
                s44 s44Var = s34Var.G;
                rfd rfdVar = new rfd(s44Var.getContext(), null);
                LinearLayout linearLayout = new LinearLayout(s44Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(pl.M(21.0f), 0, pl.M(21.0f), 0);
                ImageView imageView = new ImageView(s44Var.getContext());
                imageView.setImageResource(R.drawable.smiles_info);
                linearLayout.addView(imageView, sye.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(s44Var.getContext());
                en4.u(15.0f, 2131751121, 1, textView, null);
                uub.X(textView, wtb.n5, s44Var.a2);
                textView.setGravity(qf6.a0 ? 5 : 3);
                textView.setTypeface(pl.o());
                linearLayout.addView(textView, sye.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(s44Var.getContext());
                textView2.setText(pl.U2(qf6.M0(2131751120, null)));
                textView2.setTextSize(1, 15.0f);
                uub.X(textView2, wtb.j5, s44Var.a2);
                textView2.setGravity(qf6.a0 ? 5 : 3);
                linearLayout.addView(textView2, sye.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(s44Var.getContext());
                Object obj = s34Var.x;
                if (obj == null) {
                    obj = s44Var.X0;
                }
                textView3.setText(qf6.a0("EmojiSuggestionsUrl", null, 2131751119, obj));
                textView3.setTextSize(1, 15.0f);
                uub.X(textView3, wtb.k5, s44Var.a2);
                textView3.setGravity(qf6.a0 ? 5 : 3);
                linearLayout.addView(textView3, sye.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new p34(this, zArr, rfdVar));
                ((ly0) rfdVar.a).N = linearLayout;
                rfdVar.W0();
                break;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((dp4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    break;
                }
                break;
            case 7:
                vg5 vg5Var = (vg5) view;
                boolean z = vg5Var.E;
                ix5 ix5Var = (ix5) this.b;
                if (z) {
                    ix5Var.Z1 = null;
                    ix5Var.V1.l(vg5Var.getUid());
                    ix5Var.K1.b(vg5Var);
                    ix5Var.I0(true);
                    pl.X3(ix5Var.j1);
                    break;
                } else {
                    vg5 vg5Var2 = ix5Var.Z1;
                    if (vg5Var2 != null) {
                        vg5Var2.a();
                    }
                    ix5Var.Z1 = vg5Var;
                    vg5Var.b();
                    break;
                }
            case 8:
                ((h96) this.b).e.callOnClick();
                break;
            case 9:
                ((iz6) this.b).dismiss();
                break;
            case 10:
                lz6 lz6Var = (lz6) this.b;
                tz6 tz6Var = lz6Var.y;
                if (tz6Var.N != null) {
                    tz6Var.I.removeMessages(2);
                }
                tz6Var.N = lz6Var.v;
                boolean isActivated = view.isActivated();
                boolean z2 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) tz6Var.O.get(lz6Var.v.c);
                    i = num == null ? 1 : Math.max(1, num.intValue());
                }
                lz6Var.u(z2);
                lz6Var.x.setProgress(i);
                lz6Var.v.j(i);
                tz6Var.I.sendEmptyMessageDelayed(2, 500L);
                break;
            case 11:
                mz6 mz6Var = (mz6) this.b;
                i07 i07Var = mz6Var.B.x.f;
                g07 g07Var = mz6Var.A;
                i07Var.getClass();
                if (g07Var != null) {
                    i07.b();
                    l35 c = i07.c();
                    if (c.e instanceof wz6) {
                        oz3 b2 = c.d.b(g07Var);
                        if (b2 == null || (vz6Var = (vz6) b2.b) == null || !vz6Var.e) {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        } else {
                            ((wz6) c.e).o(Collections.singletonList(g07Var.b));
                        }
                        mz6Var.w.setVisibility(4);
                        mz6Var.x.setVisibility(0);
                        break;
                    } else {
                        knb.g("There is no currently selected dynamic group route.");
                        break;
                    }
                } else {
                    h7d.j("route must not be null");
                    break;
                }
                break;
            case 12:
                qz6 qz6Var = (qz6) this.b;
                boolean v = qz6Var.v(qz6Var.v);
                boolean z3 = !v;
                boolean e = qz6Var.v.e();
                rz6 rz6Var = qz6Var.I;
                if (!v) {
                    i07 i07Var2 = rz6Var.x.f;
                    g07 g07Var2 = qz6Var.v;
                    i07Var2.getClass();
                    if (g07Var2 == null) {
                        h7d.j("route must not be null");
                        break;
                    } else {
                        i07.b();
                        l35 c2 = i07.c();
                        if (!(c2.e instanceof wz6)) {
                            knb.g("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            oz3 b3 = c2.d.b(g07Var2);
                            if (DesugarCollections.unmodifiableList(c2.d.v).contains(g07Var2) || b3 == null || (vz6Var3 = (vz6) b3.b) == null || !vz6Var3.d) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + g07Var2);
                            } else {
                                ((wz6) c2.e).m(g07Var2.b);
                            }
                        }
                    }
                } else {
                    i07 i07Var3 = rz6Var.x.f;
                    g07 g07Var3 = qz6Var.v;
                    i07Var3.getClass();
                    if (g07Var3 == null) {
                        h7d.j("route must not be null");
                        break;
                    } else {
                        i07.b();
                        l35 c3 = i07.c();
                        if (!(c3.e instanceof wz6)) {
                            knb.g("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            oz3 b4 = c3.d.b(g07Var3);
                            if (!DesugarCollections.unmodifiableList(c3.d.v).contains(g07Var3) || b4 == null || ((vz6Var2 = (vz6) b4.b) != null && !vz6Var2.c)) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + g07Var3);
                            } else if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                            } else {
                                ((wz6) c3.e).n(g07Var3.b);
                            }
                        }
                    }
                }
                qz6Var.w(z3, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(rz6Var.x.r.v);
                    for (g07 g07Var4 : DesugarCollections.unmodifiableList(qz6Var.v.v)) {
                        if (unmodifiableList.contains(g07Var4) != z3) {
                            lz6 lz6Var2 = (lz6) rz6Var.x.M.get(g07Var4.c);
                            if (lz6Var2 instanceof qz6) {
                                ((qz6) lz6Var2).w(z3, true);
                            }
                        }
                    }
                }
                tz6 tz6Var2 = rz6Var.x;
                g07 g07Var5 = qz6Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(tz6Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (g07Var5.e()) {
                    Iterator it = DesugarCollections.unmodifiableList(g07Var5.v).iterator();
                    while (it.hasNext()) {
                        if (unmodifiableList2.contains((g07) it.next()) != z3) {
                            max += !v ? 1 : -1;
                        }
                    }
                } else {
                    max += v ? -1 : 1;
                }
                boolean z4 = tz6Var2.j0 && DesugarCollections.unmodifiableList(tz6Var2.r.v).size() > 1;
                boolean z5 = tz6Var2.j0 && max >= 2;
                if (z4 != z5) {
                    pd9 L = tz6Var2.J.L(0);
                    if (L instanceof nz6) {
                        nz6 nz6Var = (nz6) L;
                        rz6Var.D(z5 ? nz6Var.A : 0, nz6Var.a);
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
                if (((lga) this.b).a.getImageReceiver().y() != null && !((lga) this.b).a.getImageReceiver().y().l0) {
                    ((lga) this.b).a.getImageReceiver().y().J(0, false, false);
                    ((lga) this.b).a.getImageReceiver().y().D(false);
                    break;
                }
                break;
            case 15:
                l11.u((Activity) this.b, qf6.M0(2131744896, null));
                break;
            case 16:
                e3c e3cVar = ((Toolbar) this.b).f0;
                i67 i67Var = e3cVar != null ? e3cVar.b : null;
                if (i67Var != null) {
                    i67Var.collapseActionView();
                    break;
                }
                break;
            default:
                ((r5c) this.b).L0(true);
                break;
        }
    }
}
