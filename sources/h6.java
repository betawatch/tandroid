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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class h6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener;
        f17 f17Var;
        f17 f17Var2;
        f17 f17Var3;
        Message message2 = null;
        message2 = null;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((h9) this.b).b();
                break;
            case 1:
                dd ddVar = (dd) this.b;
                if (view == ddVar.i && (message = ddVar.k) != null) {
                    message2 = Message.obtain(message);
                }
                if (message2 != null) {
                    message2.sendToTarget();
                }
                ddVar.z.obtainMessage(1, ddVar.b).sendToTarget();
                break;
            case 2:
                s91 s91Var = (s91) this.b;
                v91 v91Var = s91Var.y;
                if (s91Var.n != null && v91Var.H) {
                    int i2 = -1;
                    int i3 = -1;
                    while (b < s91Var.d) {
                        t91 t91Var = (t91) s91Var.n.get(b, null);
                        if (t91Var != null) {
                            if (i2 == -1) {
                                i2 = t91Var.h;
                            }
                            i3 = t91Var.h;
                        }
                        b++;
                    }
                    if (i2 >= 0 && i3 >= 0) {
                        v91Var.Q = i2;
                        v91Var.R = i3;
                        v91Var.D0();
                        v91Var.u0();
                        break;
                    }
                }
                break;
            case 3:
                e41.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                break;
            case 4:
                mg2 mg2Var = (mg2) this.b;
                hw1 hw1Var = mg2Var.q1;
                b32 b32Var = new b32(hw1Var.getParentActivity(), hw1Var, false, false, false, hw1Var.getResourceProvider());
                mg2Var.N1 = b32Var;
                b32Var.Y0(jh6.M0(2131752098, null));
                b32 b32Var2 = mg2Var.N1;
                b32Var2.d3 = new fg2(mg2Var);
                b32Var2.X0(1, false);
                mg2Var.N1.v0();
                mg2Var.N1.p1.getClass();
                ChatAttachAlertPhotoLayout.x0();
                mg2Var.N1.show();
                mg2Var.O1 = new f6a(mg2Var, mg2Var.getContext());
                io ioVar = new io(mg2Var.getContext(), true, true, true);
                mg2Var.P1 = ioVar;
                ioVar.setTextSize(am.M(14.0f));
                mg2Var.P1.setText(jh6.M0(2131745187, null));
                mg2Var.P1.setGravity(17);
                io ioVar2 = mg2Var.P1;
                int i4 = jwb.Di;
                hxb.U(ioVar2, i4, mg2Var.H0);
                mg2Var.O1.addView(mg2Var.P1, b1f.e(-1, -2, 17));
                f6a f6aVar = mg2Var.O1;
                int M = am.M(0.0f);
                int i5 = jwb.d6;
                int w0 = jwb.w0(i5, mg2Var.H0);
                int o = vo2.o(jwb.w0(i4, mg2Var.H0), 76);
                hxb.R(f6aVar, jwb.i0(M, M, M, M, w0, o, o), hxb.M(i5), hxb.g(i4, 76), mg2Var.H0);
                mg2Var.O1.setOnClickListener(new xf2(mg2Var, b));
                mg2Var.N1.y2.addView(mg2Var.O1, b1f.e(-1, -2, 80));
                break;
            case 5:
                boolean[] zArr = new boolean[1];
                y34 y34Var = (y34) this.b;
                y44 y44Var = y34Var.G;
                xhd xhdVar = new xhd(y44Var.getContext(), null);
                LinearLayout linearLayout = new LinearLayout(y44Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(am.M(21.0f), 0, am.M(21.0f), 0);
                ImageView imageView = new ImageView(y44Var.getContext());
                imageView.setImageResource(R.drawable.smiles_info);
                linearLayout.addView(imageView, b1f.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(y44Var.getContext());
                ah4.u(15.0f, 2131751123, 1, textView, null);
                hxb.X(textView, jwb.n5, y44Var.a2);
                textView.setGravity(jh6.a0 ? 5 : 3);
                textView.setTypeface(am.o());
                linearLayout.addView(textView, b1f.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(y44Var.getContext());
                textView2.setText(am.V2(jh6.M0(2131751122, null)));
                textView2.setTextSize(1, 15.0f);
                hxb.X(textView2, jwb.j5, y44Var.a2);
                textView2.setGravity(jh6.a0 ? 5 : 3);
                linearLayout.addView(textView2, b1f.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(y44Var.getContext());
                Object obj = y34Var.x;
                if (obj == null) {
                    obj = y44Var.X0;
                }
                textView3.setText(jh6.a0("EmojiSuggestionsUrl", null, 2131751121, obj));
                textView3.setTextSize(1, 15.0f);
                hxb.X(textView3, jwb.k5, y44Var.a2);
                textView3.setGravity(jh6.a0 ? 5 : 3);
                linearLayout.addView(textView3, b1f.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new v34(this, zArr, xhdVar));
                ((vy0) xhdVar.a).N = linearLayout;
                xhdVar.U0();
                break;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((rp4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    break;
                }
                break;
            case 7:
                li5 li5Var = (li5) view;
                boolean z = li5Var.E;
                yy5 yy5Var = (yy5) this.b;
                if (z) {
                    yy5Var.Z1 = null;
                    yy5Var.V1.l(li5Var.getUid());
                    yy5Var.K1.b(li5Var);
                    yy5Var.I0(true);
                    am.Y3(yy5Var.j1);
                    break;
                } else {
                    li5 li5Var2 = yy5Var.Z1;
                    if (li5Var2 != null) {
                        li5Var2.a();
                    }
                    yy5Var.Z1 = li5Var;
                    li5Var.b();
                    break;
                }
            case 8:
                ((bb6) this.b).e.callOnClick();
                break;
            case 9:
                ((s07) this.b).dismiss();
                break;
            case 10:
                v07 v07Var = (v07) this.b;
                d17 d17Var = v07Var.y;
                if (d17Var.N != null) {
                    d17Var.I.removeMessages(2);
                }
                d17Var.N = v07Var.v;
                boolean isActivated = view.isActivated();
                boolean z2 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) d17Var.O.get(v07Var.v.c);
                    i = num == null ? 1 : Math.max(1, num.intValue());
                }
                v07Var.u(z2);
                v07Var.x.setProgress(i);
                v07Var.v.j(i);
                d17Var.I.sendEmptyMessageDelayed(2, 500L);
                break;
            case 11:
                w07 w07Var = (w07) this.b;
                r17 r17Var = w07Var.B.x.f;
                p17 p17Var = w07Var.A;
                r17Var.getClass();
                if (p17Var != null) {
                    r17.b();
                    e55 c = r17.c();
                    if (c.e instanceof g17) {
                        w64 b2 = c.d.b(p17Var);
                        if (b2 == null || (f17Var = (f17) b2.b) == null || !f17Var.e) {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        } else {
                            ((g17) c.e).o(Collections.singletonList(p17Var.b));
                        }
                        w07Var.w.setVisibility(4);
                        w07Var.x.setVisibility(0);
                        break;
                    } else {
                        xpb.d("There is no currently selected dynamic group route.");
                        break;
                    }
                } else {
                    t8d.i("route must not be null");
                    break;
                }
                break;
            case 12:
                a17 a17Var = (a17) this.b;
                boolean v = a17Var.v(a17Var.v);
                boolean z3 = !v;
                boolean e = a17Var.v.e();
                b17 b17Var = a17Var.I;
                if (!v) {
                    r17 r17Var2 = b17Var.x.f;
                    p17 p17Var2 = a17Var.v;
                    r17Var2.getClass();
                    if (p17Var2 == null) {
                        t8d.i("route must not be null");
                        break;
                    } else {
                        r17.b();
                        e55 c2 = r17.c();
                        if (!(c2.e instanceof g17)) {
                            xpb.d("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            w64 b3 = c2.d.b(p17Var2);
                            if (DesugarCollections.unmodifiableList(c2.d.v).contains(p17Var2) || b3 == null || (f17Var3 = (f17) b3.b) == null || !f17Var3.d) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + p17Var2);
                            } else {
                                ((g17) c2.e).m(p17Var2.b);
                            }
                        }
                    }
                } else {
                    r17 r17Var3 = b17Var.x.f;
                    p17 p17Var3 = a17Var.v;
                    r17Var3.getClass();
                    if (p17Var3 == null) {
                        t8d.i("route must not be null");
                        break;
                    } else {
                        r17.b();
                        e55 c3 = r17.c();
                        if (!(c3.e instanceof g17)) {
                            xpb.d("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            w64 b4 = c3.d.b(p17Var3);
                            if (!DesugarCollections.unmodifiableList(c3.d.v).contains(p17Var3) || b4 == null || ((f17Var2 = (f17) b4.b) != null && !f17Var2.c)) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + p17Var3);
                            } else if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                            } else {
                                ((g17) c3.e).n(p17Var3.b);
                            }
                        }
                    }
                }
                a17Var.w(z3, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(b17Var.x.r.v);
                    for (p17 p17Var4 : DesugarCollections.unmodifiableList(a17Var.v.v)) {
                        if (unmodifiableList.contains(p17Var4) != z3) {
                            v07 v07Var2 = (v07) b17Var.x.M.get(p17Var4.c);
                            if (v07Var2 instanceof a17) {
                                ((a17) v07Var2).w(z3, true);
                            }
                        }
                    }
                }
                d17 d17Var2 = b17Var.x;
                p17 p17Var5 = a17Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(d17Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (p17Var5.e()) {
                    Iterator it = DesugarCollections.unmodifiableList(p17Var5.v).iterator();
                    while (it.hasNext()) {
                        if (unmodifiableList2.contains((p17) it.next()) != z3) {
                            max += !v ? 1 : -1;
                        }
                    }
                } else {
                    max += v ? -1 : 1;
                }
                boolean z4 = d17Var2.j0 && DesugarCollections.unmodifiableList(d17Var2.r.v).size() > 1;
                boolean z5 = d17Var2.j0 && max >= 2;
                if (z4 != z5) {
                    zf9 L = d17Var2.J.L(0);
                    if (L instanceof x07) {
                        x07 x07Var = (x07) L;
                        b17Var.D(z5 ? x07Var.A : 0, x07Var.a);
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
                if (((ria) this.b).a.getImageReceiver().y() != null && !((ria) this.b).a.getImageReceiver().y().l0) {
                    ((ria) this.b).a.getImageReceiver().y().J(0, false, false);
                    ((ria) this.b).a.getImageReceiver().y().D(false);
                    break;
                }
                break;
            case 15:
                v11.u((Activity) this.b, jh6.M0(2131744831, null));
                break;
            case 16:
                n5c n5cVar = ((Toolbar) this.b).f0;
                q77 q77Var = n5cVar != null ? n5cVar.b : null;
                if (q77Var != null) {
                    q77Var.collapseActionView();
                    break;
                }
                break;
            default:
                ((z7c) this.b).M0(true);
                break;
        }
    }
}
