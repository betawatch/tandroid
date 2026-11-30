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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
        ey6 ey6Var;
        ey6 ey6Var2;
        ey6 ey6Var3;
        Message message2 = null;
        message2 = null;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((f9) this.b).b();
                break;
            case 1:
                tc tcVar = (tc) this.b;
                if (view == tcVar.i && (message = tcVar.k) != null) {
                    message2 = Message.obtain(message);
                }
                if (message2 != null) {
                    message2.sendToTarget();
                }
                tcVar.z.obtainMessage(1, tcVar.b).sendToTarget();
                break;
            case 2:
                i81 i81Var = (i81) this.b;
                l81 l81Var = i81Var.y;
                if (i81Var.n != null && l81Var.H) {
                    int i2 = -1;
                    int i3 = -1;
                    while (b < i81Var.d) {
                        j81 j81Var = (j81) i81Var.n.get(b, null);
                        if (j81Var != null) {
                            if (i2 == -1) {
                                i2 = j81Var.h;
                            }
                            i3 = j81Var.h;
                        }
                        b++;
                    }
                    if (i2 >= 0 && i3 >= 0) {
                        l81Var.Q = i2;
                        l81Var.R = i3;
                        l81Var.B0();
                        l81Var.s0();
                        break;
                    }
                }
                break;
            case 3:
                w21.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                break;
            case 4:
                ye2 ye2Var = (ye2) this.b;
                cv1 cv1Var = ye2Var.u1;
                s12 s12Var = new s12(cv1Var.getParentActivity(), cv1Var, false, false, false, cv1Var.getResourceProvider());
                ye2Var.R1 = s12Var;
                s12Var.n = true;
                s12Var.w1(xd6.M0(2131752096, null));
                s12 s12Var2 = ye2Var.R1;
                s12Var2.W3 = new re2(ye2Var);
                s12Var2.u1(1, false);
                ye2Var.R1.a1();
                ye2Var.R1.d2.getClass();
                ChatAttachAlertPhotoLayout.i0();
                ye2Var.R1.show();
                ye2Var.S1 = new st(ye2Var, ye2Var.getContext());
                in inVar = new in(ye2Var.getContext(), true, true, true);
                ye2Var.T1 = inVar;
                inVar.setTextSize(hl.M(14.0f));
                ye2Var.T1.setText(xd6.M0(2131745257, null));
                ye2Var.T1.setGravity(17);
                in inVar2 = ye2Var.T1;
                int i4 = xrb.Fi;
                vsb.U(inVar2, i4, ye2Var.J0);
                ye2Var.S1.addView(ye2Var.T1, rwe.e(-1, -2, 17));
                st stVar = ye2Var.S1;
                int M = hl.M(0.0f);
                int i5 = xrb.d6;
                int v0 = xrb.v0(i5, ye2Var.J0);
                int o = fn2.o(xrb.v0(i4, ye2Var.J0), 76);
                vsb.R(stVar, xrb.i0(M, M, M, M, v0, o, o), vsb.M(i5), vsb.g(i4, 76), ye2Var.J0);
                ye2Var.S1.setOnClickListener(new je2(ye2Var, b));
                ye2Var.R1.o3.addView(ye2Var.S1, rwe.e(-1, -2, 80));
                break;
            case 5:
                boolean[] zArr = new boolean[1];
                a24 a24Var = (a24) this.b;
                a34 a34Var = a24Var.G;
                pdd pddVar = new pdd(a34Var.getContext(), (trb) null);
                LinearLayout linearLayout = new LinearLayout(a34Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(hl.M(21.0f), 0, hl.M(21.0f), 0);
                ImageView imageView = new ImageView(a34Var.getContext());
                imageView.setImageResource(R.drawable.smiles_info);
                linearLayout.addView(imageView, rwe.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(a34Var.getContext());
                se4.v(15.0f, 2131751121, 1, textView, null);
                vsb.X(textView, xrb.n5, a34Var.a2);
                textView.setGravity(xd6.a0 ? 5 : 3);
                textView.setTypeface(hl.o());
                linearLayout.addView(textView, rwe.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(a34Var.getContext());
                textView2.setText(hl.T2(xd6.M0(2131751120, null)));
                textView2.setTextSize(1, 15.0f);
                vsb.X(textView2, xrb.j5, a34Var.a2);
                textView2.setGravity(xd6.a0 ? 5 : 3);
                linearLayout.addView(textView2, rwe.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(a34Var.getContext());
                Object obj = a24Var.x;
                if (obj == null) {
                    obj = a34Var.X0;
                }
                textView3.setText(xd6.a0("EmojiSuggestionsUrl", null, 2131751119, obj));
                textView3.setTextSize(1, 15.0f);
                vsb.X(textView3, xrb.k5, a34Var.a2);
                textView3.setGravity(xd6.a0 ? 5 : 3);
                linearLayout.addView(textView3, rwe.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new x14(this, zArr, pddVar));
                ((nx0) pddVar.b).O = linearLayout;
                pddVar.p1();
                break;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((ln4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    break;
                }
                break;
            case 7:
                bf5 bf5Var = (bf5) view;
                boolean z = bf5Var.E;
                ov5 ov5Var = (ov5) this.b;
                if (z) {
                    ov5Var.d2 = null;
                    ov5Var.Z1.l(bf5Var.getUid());
                    ov5Var.O1.b(bf5Var);
                    ov5Var.O0(true);
                    hl.W3(ov5Var.n1);
                    break;
                } else {
                    bf5 bf5Var2 = ov5Var.d2;
                    if (bf5Var2 != null) {
                        bf5Var2.a();
                    }
                    ov5Var.d2 = bf5Var;
                    bf5Var.b();
                    break;
                }
            case 8:
                ((p76) this.b).e.callOnClick();
                break;
            case 9:
                ((rx6) this.b).dismiss();
                break;
            case 10:
                ux6 ux6Var = (ux6) this.b;
                cy6 cy6Var = ux6Var.y;
                if (cy6Var.N != null) {
                    cy6Var.I.removeMessages(2);
                }
                cy6Var.N = ux6Var.v;
                boolean isActivated = view.isActivated();
                boolean z2 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) cy6Var.O.get(ux6Var.v.c);
                    i = num == null ? 1 : Math.max(1, num.intValue());
                }
                ux6Var.u(z2);
                ux6Var.x.setProgress(i);
                ux6Var.v.j(i);
                cy6Var.I.sendEmptyMessageDelayed(2, 500L);
                break;
            case 11:
                vx6 vx6Var = (vx6) this.b;
                qy6 qy6Var = vx6Var.B.x.f;
                oy6 oy6Var = vx6Var.A;
                qy6Var.getClass();
                if (oy6Var != null) {
                    qy6.b();
                    s15 c = qy6.c();
                    if (c.e instanceof fy6) {
                        zh4 b2 = c.d.b(oy6Var);
                        if (b2 == null || (ey6Var = (ey6) b2.b) == null || !ey6Var.e) {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        } else {
                            ((fy6) c.e).o(Collections.singletonList(oy6Var.b));
                        }
                        vx6Var.w.setVisibility(4);
                        vx6Var.x.setVisibility(0);
                        break;
                    } else {
                        llb.g("There is no currently selected dynamic group route.");
                        break;
                    }
                } else {
                    p4d.j("route must not be null");
                    break;
                }
                break;
            case 12:
                zx6 zx6Var = (zx6) this.b;
                boolean v = zx6Var.v(zx6Var.v);
                boolean z3 = !v;
                boolean e = zx6Var.v.e();
                ay6 ay6Var = zx6Var.I;
                if (!v) {
                    qy6 qy6Var2 = ay6Var.x.f;
                    oy6 oy6Var2 = zx6Var.v;
                    qy6Var2.getClass();
                    if (oy6Var2 == null) {
                        p4d.j("route must not be null");
                        break;
                    } else {
                        qy6.b();
                        s15 c2 = qy6.c();
                        if (!(c2.e instanceof fy6)) {
                            llb.g("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            zh4 b3 = c2.d.b(oy6Var2);
                            if (DesugarCollections.unmodifiableList(c2.d.v).contains(oy6Var2) || b3 == null || (ey6Var3 = (ey6) b3.b) == null || !ey6Var3.d) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + oy6Var2);
                            } else {
                                ((fy6) c2.e).m(oy6Var2.b);
                            }
                        }
                    }
                } else {
                    qy6 qy6Var3 = ay6Var.x.f;
                    oy6 oy6Var3 = zx6Var.v;
                    qy6Var3.getClass();
                    if (oy6Var3 == null) {
                        p4d.j("route must not be null");
                        break;
                    } else {
                        qy6.b();
                        s15 c3 = qy6.c();
                        if (!(c3.e instanceof fy6)) {
                            llb.g("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            zh4 b4 = c3.d.b(oy6Var3);
                            if (!DesugarCollections.unmodifiableList(c3.d.v).contains(oy6Var3) || b4 == null || ((ey6Var2 = (ey6) b4.b) != null && !ey6Var2.c)) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + oy6Var3);
                            } else if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                            } else {
                                ((fy6) c3.e).n(oy6Var3.b);
                            }
                        }
                    }
                }
                zx6Var.w(z3, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(ay6Var.x.r.v);
                    for (oy6 oy6Var4 : DesugarCollections.unmodifiableList(zx6Var.v.v)) {
                        if (unmodifiableList.contains(oy6Var4) != z3) {
                            ux6 ux6Var2 = (ux6) ay6Var.x.M.get(oy6Var4.c);
                            if (ux6Var2 instanceof zx6) {
                                ((zx6) ux6Var2).w(z3, true);
                            }
                        }
                    }
                }
                cy6 cy6Var2 = ay6Var.x;
                oy6 oy6Var5 = zx6Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(cy6Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (oy6Var5.e()) {
                    Iterator it = DesugarCollections.unmodifiableList(oy6Var5.v).iterator();
                    while (it.hasNext()) {
                        if (unmodifiableList2.contains((oy6) it.next()) != z3) {
                            max += !v ? 1 : -1;
                        }
                    }
                } else {
                    max += v ? -1 : 1;
                }
                boolean z4 = cy6Var2.j0 && DesugarCollections.unmodifiableList(cy6Var2.r.v).size() > 1;
                boolean z5 = cy6Var2.j0 && max >= 2;
                if (z4 != z5) {
                    ub9 L = cy6Var2.J.L(0);
                    if (L instanceof wx6) {
                        wx6 wx6Var = (wx6) L;
                        ay6Var.D(z5 ? wx6Var.A : 0, wx6Var.a);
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
                if (((rea) this.b).a.getImageReceiver().y() != null && !((rea) this.b).a.getImageReceiver().y().l0) {
                    ((rea) this.b).a.getImageReceiver().y().I(0, false, false);
                    ((rea) this.b).a.getImageReceiver().y().C(false);
                    break;
                }
                break;
            case 15:
                n01.u((Activity) this.b, xd6.M0(2131744904, null));
                break;
            case 16:
                c1c c1cVar = ((Toolbar) this.b).f0;
                p47 p47Var = c1cVar != null ? c1cVar.b : null;
                if (p47Var != null) {
                    p47Var.collapseActionView();
                    break;
                }
                break;
            default:
                ((r3c) this.b).K0(true);
                break;
        }
    }
}
