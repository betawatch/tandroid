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
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class i6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener;
        fx6 fx6Var;
        fx6 fx6Var2;
        fx6 fx6Var3;
        Message message2 = null;
        message2 = null;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((i9) this.b).b();
                break;
            case 1:
                de deVar = (de) this.b;
                if (view == deVar.i && (message = deVar.k) != null) {
                    message2 = Message.obtain(message);
                }
                if (message2 != null) {
                    message2.sendToTarget();
                }
                deVar.z.obtainMessage(1, deVar.b).sendToTarget();
                break;
            case 2:
                h91 h91Var = (h91) this.b;
                k91 k91Var = h91Var.y;
                if (h91Var.n != null && k91Var.K) {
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
                        k91Var.T = i2;
                        k91Var.U = i3;
                        k91Var.K0();
                        k91Var.B0();
                        break;
                    }
                }
                break;
            case 3:
                w31.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                break;
            case 4:
                be2 be2Var = (be2) this.b;
                ku1 ku1Var = be2Var.t1;
                f12 f12Var = new f12(ku1Var.getParentActivity(), ku1Var, false, false, false, ku1Var.getResourceProvider());
                be2Var.Q1 = f12Var;
                f12Var.Y0(md6.M0(2131752062, null));
                f12 f12Var2 = be2Var.Q1;
                f12Var2.g3 = new t25(be2Var);
                f12Var2.X0(1, false);
                be2Var.Q1.v0();
                be2Var.Q1.s1.getClass();
                ChatAttachAlertPhotoLayout.D0();
                be2Var.Q1.show();
                be2Var.R1 = new ey9(be2Var, be2Var.getContext());
                xo xoVar = new xo(be2Var.getContext(), true, true, true);
                be2Var.S1 = xoVar;
                xoVar.setTextSize(pm.M(14.0f));
                be2Var.S1.setText(md6.M0(2131745060, null));
                be2Var.S1.setGravity(17);
                xo xoVar2 = be2Var.S1;
                int i4 = eve.xi;
                fwe.U(xoVar2, i4, be2Var.K0);
                be2Var.R1.addView(be2Var.S1, f2i.e(-1, -2, 17));
                ey9 ey9Var = be2Var.R1;
                int M = pm.M(0.0f);
                int i5 = eve.X5;
                int u0 = eve.u0(i5, be2Var.K0);
                int p = im2.p(eve.u0(i4, be2Var.K0), 76);
                fwe.R(ey9Var, eve.h0(M, M, M, M, u0, p, p), fwe.M(i5), fwe.g(i4, 76), be2Var.K0);
                be2Var.R1.setOnClickListener(new qd2(be2Var, b));
                be2Var.Q1.B2.addView(be2Var.R1, f2i.e(-1, -2, 80));
                break;
            case 5:
                boolean[] zArr = new boolean[1];
                h14 h14Var = (h14) this.b;
                d24 d24Var = h14Var.J;
                t25 t25Var = new t25(d24Var.getContext(), null);
                LinearLayout linearLayout = new LinearLayout(d24Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(pm.M(21.0f), 0, pm.M(21.0f), 0);
                ImageView imageView = new ImageView(d24Var.getContext());
                imageView.setImageResource(R.drawable.smiles_info);
                linearLayout.addView(imageView, f2i.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(d24Var.getContext());
                vd4.v(15.0f, 2131751087, 1, textView, null);
                fwe.X(textView, eve.h5, d24Var.d2);
                textView.setGravity(md6.a0 ? 5 : 3);
                textView.setTypeface(pm.o());
                linearLayout.addView(textView, f2i.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(d24Var.getContext());
                textView2.setText(pm.X2(md6.M0(2131751086, null)));
                textView2.setTextSize(1, 15.0f);
                fwe.X(textView2, eve.d5, d24Var.d2);
                textView2.setGravity(md6.a0 ? 5 : 3);
                linearLayout.addView(textView2, f2i.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(d24Var.getContext());
                Object obj = h14Var.x;
                if (obj == null) {
                    obj = d24Var.a1;
                }
                textView3.setText(md6.a0("EmojiSuggestionsUrl", null, 2131751085, obj));
                textView3.setTextSize(1, 15.0f);
                fwe.X(textView3, eve.e5, d24Var.d2);
                textView3.setGravity(md6.a0 ? 5 : 3);
                linearLayout.addView(textView3, f2i.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new iw1(this, zArr, t25Var, r10));
                ((ny0) t25Var.a).Q = linearLayout;
                t25Var.K();
                break;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((wm4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    break;
                }
                break;
            case 7:
                we5 we5Var = (we5) view;
                boolean z = we5Var.H;
                xu5 xu5Var = (xu5) this.b;
                if (z) {
                    xu5Var.c2 = null;
                    xu5Var.Y1.l(we5Var.getUid());
                    xu5Var.N1.b(we5Var);
                    xu5Var.J0(true);
                    pm.a4(xu5Var.m1);
                    break;
                } else {
                    we5 we5Var2 = xu5Var.c2;
                    if (we5Var2 != null) {
                        we5Var2.a();
                    }
                    xu5Var.c2 = we5Var;
                    we5Var.b();
                    break;
                }
            case 8:
                nb nbVar = (nb) view.getParent();
                ArrayList arrayList = new ArrayList();
                arrayList.add(nbVar.getCurrentChannel());
                u56 u56Var = (u56) ((xc) this.b).d;
                int i6 = u56.Q2;
                u56Var.k1(arrayList);
                break;
            case 9:
                ((s66) this.b).e.callOnClick();
                break;
            case 10:
                ((sw6) this.b).dismiss();
                break;
            case 11:
                vw6 vw6Var = (vw6) this.b;
                dx6 dx6Var = vw6Var.y;
                if (dx6Var.Q != null) {
                    dx6Var.L.removeMessages(2);
                }
                dx6Var.Q = vw6Var.v;
                boolean isActivated = view.isActivated();
                boolean z2 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) dx6Var.R.get(vw6Var.v.c);
                    i = num == null ? 1 : Math.max(1, num.intValue());
                }
                vw6Var.u(z2);
                vw6Var.x.setProgress(i);
                vw6Var.v.j(i);
                dx6Var.L.sendEmptyMessageDelayed(2, 500L);
                break;
            case 12:
                ww6 ww6Var = (ww6) this.b;
                sx6 sx6Var = ww6Var.B.x.f;
                qx6 qx6Var = ww6Var.A;
                sx6Var.getClass();
                if (qx6Var != null) {
                    sx6.b();
                    x25 c = sx6.c();
                    if (c.e instanceof gx6) {
                        ya3 b2 = c.d.b(qx6Var);
                        if (b2 == null || (fx6Var = (fx6) b2.b) == null || !fx6Var.e) {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        } else {
                            ((gx6) c.e).o(Collections.singletonList(qx6Var.b));
                        }
                        ww6Var.w.setVisibility(4);
                        ww6Var.x.setVisibility(0);
                        break;
                    } else {
                        fce.b("There is no currently selected dynamic group route.");
                        break;
                    }
                } else {
                    tag.j("route must not be null");
                    break;
                }
            case 13:
                ax6 ax6Var = (ax6) this.b;
                boolean v = ax6Var.v(ax6Var.v);
                boolean z3 = !v;
                boolean e = ax6Var.v.e();
                bx6 bx6Var = ax6Var.I;
                if (!v) {
                    sx6 sx6Var2 = bx6Var.x.f;
                    qx6 qx6Var2 = ax6Var.v;
                    sx6Var2.getClass();
                    if (qx6Var2 == null) {
                        tag.j("route must not be null");
                        break;
                    } else {
                        sx6.b();
                        x25 c2 = sx6.c();
                        if (!(c2.e instanceof gx6)) {
                            fce.b("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            ya3 b3 = c2.d.b(qx6Var2);
                            if (DesugarCollections.unmodifiableList(c2.d.v).contains(qx6Var2) || b3 == null || (fx6Var3 = (fx6) b3.b) == null || !fx6Var3.d) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + qx6Var2);
                            } else {
                                ((gx6) c2.e).m(qx6Var2.b);
                            }
                        }
                    }
                } else {
                    sx6 sx6Var3 = bx6Var.x.f;
                    qx6 qx6Var3 = ax6Var.v;
                    sx6Var3.getClass();
                    if (qx6Var3 == null) {
                        tag.j("route must not be null");
                        break;
                    } else {
                        sx6.b();
                        x25 c3 = sx6.c();
                        if (!(c3.e instanceof gx6)) {
                            fce.b("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            ya3 b4 = c3.d.b(qx6Var3);
                            if (!DesugarCollections.unmodifiableList(c3.d.v).contains(qx6Var3) || b4 == null || ((fx6Var2 = (fx6) b4.b) != null && !fx6Var2.c)) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + qx6Var3);
                            } else if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                            } else {
                                ((gx6) c3.e).n(qx6Var3.b);
                            }
                        }
                    }
                }
                ax6Var.w(z3, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(bx6Var.x.r.v);
                    for (qx6 qx6Var4 : DesugarCollections.unmodifiableList(ax6Var.v.v)) {
                        if (unmodifiableList.contains(qx6Var4) != z3) {
                            vw6 vw6Var2 = (vw6) bx6Var.x.P.get(qx6Var4.c);
                            if (vw6Var2 instanceof ax6) {
                                ((ax6) vw6Var2).w(z3, true);
                            }
                        }
                    }
                }
                dx6 dx6Var2 = bx6Var.x;
                qx6 qx6Var5 = ax6Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(dx6Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (qx6Var5.e()) {
                    Iterator it = DesugarCollections.unmodifiableList(qx6Var5.v).iterator();
                    while (it.hasNext()) {
                        if (unmodifiableList2.contains((qx6) it.next()) != z3) {
                            max += !v ? 1 : -1;
                        }
                    }
                } else {
                    max += v ? -1 : 1;
                }
                byte b5 = (!dx6Var2.m0 || DesugarCollections.unmodifiableList(dx6Var2.r.v).size() <= 1) ? (byte) 0 : (byte) 1;
                r10 = (!dx6Var2.m0 || max < 2) ? (byte) 0 : (byte) 1;
                if (b5 != r10) {
                    z89 N = dx6Var2.M.N(0);
                    if (N instanceof xw6) {
                        xw6 xw6Var = (xw6) N;
                        bx6Var.D(r10 != 0 ? xw6Var.A : 0, xw6Var.a);
                        break;
                    }
                }
                break;
            case 14:
                MediaRouteExpandCollapseButton mediaRouteExpandCollapseButton = (MediaRouteExpandCollapseButton) this.b;
                AnimationDrawable animationDrawable = mediaRouteExpandCollapseButton.e;
                AnimationDrawable animationDrawable2 = mediaRouteExpandCollapseButton.d;
                boolean z4 = mediaRouteExpandCollapseButton.n;
                mediaRouteExpandCollapseButton.n = !z4;
                if (z4) {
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
            case 15:
                rv9 rv9Var = (rv9) ((xc) this.b).d;
                for (int i7 = 0; i7 < rv9Var.e.size(); i7++) {
                    n57 n57Var = (n57) rv9Var.e.get(i7);
                    boolean z5 = rv9Var.L;
                    int i8 = yhf.w0;
                    if (z5) {
                        sc4.I(l5.a(i8).a).g(n57Var.I0());
                    } else {
                        sc4.I(l5.a(i8).a).a0(n57Var.I0(), n57Var, 0, 0);
                        cr3.q(rv9Var.d).y();
                    }
                }
                rv9Var.d(true);
                break;
            case 16:
                p39 p39Var = (p39) ((db1) this.b).n1;
                if (!p39Var.b() && p39Var.getAnimatedDrawable() != null) {
                    p39Var.getAnimatedDrawable().I(40);
                    p39Var.d();
                    break;
                }
                break;
            case 17:
                if (((caa) this.b).a.getImageReceiver().x() != null && !((caa) this.b).a.getImageReceiver().x().m0) {
                    ((caa) this.b).a.getImageReceiver().x().J(0, false, false);
                    ((caa) this.b).a.getImageReceiver().x().D(false);
                    break;
                }
                break;
            case 18:
                i4h.u((Activity) this.b, md6.M0(2131744672, null));
                break;
            default:
                i4f i4fVar = ((Toolbar) this.b).i0;
                j37 j37Var = i4fVar != null ? i4fVar.b : null;
                if (j37Var != null) {
                    j37Var.collapseActionView();
                    break;
                }
                break;
        }
    }
}
