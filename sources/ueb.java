// default package

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class ueb implements qkb {
    public final ye9 a;
    public final kz8 b;
    public final int[] c;
    public final boolean d;
    public teb e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public ueb(ye9 ye9Var, boolean z) {
        this.c = new int[2];
        this.a = ye9Var;
        this.d = z;
        this.b = null;
    }

    public static ueb a(ye9 ye9Var) {
        return new ueb(ye9Var, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(rkb rkbVar) {
        View view = rkbVar.g;
        if (view == 0) {
            return;
        }
        if (view instanceof seb) {
            ((seb) view).b(this.c);
            rkbVar.h = r1[0];
            rkbVar.i = r1[1] - this.s;
            return;
        }
        if (view instanceof bn0) {
            rkbVar.h = ((bn0) view).g3;
            rkbVar.i = (view.getMeasuredHeight() - rkbVar.g.getPaddingBottom()) - this.s;
        } else {
            rkbVar.h = view.getPaddingTop();
            rkbVar.i = (rkbVar.g.getMeasuredHeight() - rkbVar.g.getPaddingBottom()) - this.s;
        }
    }

    @Override // qkb
    public final void h(boolean z) {
        teb tebVar = this.e;
        if (tebVar != null) {
            tebVar.h(z);
        }
    }

    @Override // qkb
    public final boolean o(long j, int i, int i2, int i3, rkb rkbVar) {
        okb okbVar = null;
        rkbVar.a = null;
        rkbVar.b = null;
        rkbVar.c = null;
        rkbVar.e = null;
        ye9 ye9Var = this.a;
        yi3 yi3Var = (ye9Var == null || !(ye9Var.getParent() instanceof yi3)) ? null : (yi3) ye9Var.getParent();
        ViewGroup viewGroup = (yi3Var == null || yi3Var.g()) ? ye9Var : yi3Var.r;
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        }
        if (viewGroup != null) {
            int i4 = 0;
            while (i4 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt instanceof xi3) {
                    xi3 xi3Var = (xi3) childAt;
                    if (xi3Var.F == j) {
                        rkbVar.a = childAt;
                        rkbVar.b = xi3Var.r;
                        rkbVar.m = xi3Var.P;
                        rkbVar.d = xi3Var.S;
                        yi3 yi3Var2 = (yi3) xi3Var.getParent().getParent();
                        rkbVar.g = yi3Var2;
                        rkbVar.i = 0.0f;
                        rkbVar.h = 0.0f;
                        rkbVar.k = 1.0f;
                        if (xi3Var.H && yi3Var2.g()) {
                            rkbVar.f = new una(new Path(), (byte) 19);
                            return true;
                        }
                        rkbVar.f = okbVar;
                        return true;
                    }
                } else if (childAt instanceof xh3) {
                    xh3 xh3Var = (xh3) childAt;
                    ImageReceiver imageReceiver = xh3Var.Y1;
                    ph3 ph3Var = xh3Var.u0;
                    long dialogId = xh3Var.getDialogId();
                    boolean z = this.d;
                    if ((dialogId == j && !z) || (z && xh3Var.U())) {
                        rkbVar.a = childAt;
                        rkbVar.m = ph3Var;
                        rkbVar.b = imageReceiver;
                        rkbVar.g = (View) xh3Var.getParent();
                        if (z) {
                            rkbVar.l = imageReceiver;
                            boolean z2 = ph3Var.w;
                        }
                        rkbVar.k = 1.0f;
                        b(rkbVar);
                        return true;
                    }
                } else if (childAt instanceof td2) {
                    td2 td2Var = (td2) childAt;
                    if (td2Var.getMessageObject().f1() == i) {
                        rkbVar.a = childAt;
                        if (i3 == 1 || i3 == 2) {
                            rkbVar.c = td2Var.getPhotoImage();
                        } else {
                            rkbVar.c = td2Var.V7;
                        }
                        rkbVar.g = (View) td2Var.getParent();
                        rkbVar.k = 1.0f;
                        b(rkbVar);
                        return true;
                    }
                } else if (childAt instanceof mm1) {
                    mm1 mm1Var = (mm1) childAt;
                    if (mm1Var.getMessageObject().f1() == i) {
                        rkbVar.a = childAt;
                        if (mm1Var.getMessageObject().k.media.storyItem.noforwards) {
                            rkbVar.b = mm1Var.getPhotoImage();
                        } else {
                            rkbVar.c = mm1Var.getPhotoImage();
                        }
                        rkbVar.g = (View) mm1Var.getParent();
                        rkbVar.k = 1.0f;
                        b(rkbVar);
                        return true;
                    }
                } else if ((childAt instanceof hra) && ye9Var != null) {
                    hra hraVar = (hra) childAt;
                    ca7 messageObject = hraVar.getMessageObject();
                    if ((hraVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.x4() && messageObject.f1() == i2 && messageObject.l.dialogId == j)) {
                        fe9 fastScroll = ye9Var.getFastScroll();
                        int[] iArr = new int[2];
                        if (fastScroll != null) {
                            fastScroll.getLocationInWindow(iArr);
                        }
                        rkbVar.a = childAt;
                        rkbVar.c = hraVar.c;
                        rkbVar.e = new zb8((Object) hraVar, (Object) fastScroll, (Object) iArr, (byte) 15);
                        rkbVar.g = (View) hraVar.getParent();
                        rkbVar.k = 1.0f;
                        b(rkbVar);
                        return true;
                    }
                } else if (childAt instanceof ajc) {
                    ajc ajcVar = (ajc) childAt;
                    if (ajcVar.getDialogId() == j) {
                        uc0 uc0Var = ajcVar.a;
                        rkbVar.a = uc0Var;
                        rkbVar.m = ajcVar.U;
                        rkbVar.b = uc0Var.getImageReceiver();
                        rkbVar.g = (View) ajcVar.getParent();
                        rkbVar.k = 1.0f;
                        b(rkbVar);
                        return true;
                    }
                } else if (childAt instanceof bb9) {
                    bb9 bb9Var = (bb9) childAt;
                    lf0 lf0Var = bb9Var.h;
                    if (bb9Var.E != j) {
                        continue;
                    } else {
                        boolean z3 = (lf0Var == null || lf0Var.getImageReceiver() == null || lf0Var.getImageReceiver().T == null) ? false : true;
                        if (bb9Var.n == i2 && z3) {
                            rkbVar.a = lf0Var;
                            rkbVar.c = lf0Var.getImageReceiver();
                            rkbVar.g = (View) bb9Var.getParent();
                            float alphaInternal = bb9Var.getAlphaInternal() * bb9Var.getAlpha();
                            rkbVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                rkbVar.j = paint;
                                paint.setColor(jwb.w0(jwb.h5, bb9Var.getResourcesProvider()));
                            }
                            b(rkbVar);
                            return true;
                        }
                        if (!z3) {
                            ab9 ab9Var = bb9Var.c;
                            rkbVar.a = ab9Var;
                            rkbVar.m = bb9Var.F;
                            rkbVar.b = ab9Var.getImageReceiver();
                            rkbVar.g = (View) bb9Var.getParent();
                            float alphaInternal2 = bb9Var.getAlphaInternal() * bb9Var.getAlpha();
                            rkbVar.k = alphaInternal2;
                            if (alphaInternal2 < 1.0f) {
                                Paint paint2 = new Paint(1);
                                rkbVar.j = paint2;
                                paint2.setColor(jwb.w0(jwb.h5, bb9Var.getResourcesProvider()));
                            }
                            b(rkbVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof b39) {
                    b39 b39Var = (b39) childAt;
                    if (b39Var.getDialogId() == j) {
                        rkbVar.a = b39Var;
                        rkbVar.m = b39Var.v0;
                        rkbVar.b = b39Var.n;
                        rkbVar.g = (View) b39Var.getParent();
                        rkbVar.k = 1.0f;
                        b(rkbVar);
                        return true;
                    }
                } else if (childAt instanceof fab) {
                    fab fabVar = (fab) childAt;
                    if (fabVar.getPostInfo().b() == i2) {
                        rkbVar.a = fabVar.getImageView();
                        rkbVar.m = fabVar.getStoryAvatarParams();
                        rkbVar.c = fabVar.getImageView().getImageReceiver();
                        rkbVar.g = (View) fabVar.getParent();
                        rkbVar.k = 1.0f;
                        b(rkbVar);
                        return true;
                    }
                } else if (childAt instanceof ip6) {
                    ip6 ip6Var = (ip6) childAt;
                    if (ip6Var.getStoryItem() != null && ip6Var.getStoryItem().dialogId == j && ip6Var.getStoryItem().messageId == i) {
                        rkbVar.a = ip6Var.getAvatarImageView();
                        rkbVar.m = ip6Var.getStoryAvatarParams();
                        rkbVar.b = ip6Var.getAvatarImageView().getImageReceiver();
                        rkbVar.g = (View) ip6Var.getParent();
                        rkbVar.k = 1.0f;
                        b(rkbVar);
                        return true;
                    }
                } else {
                    continue;
                }
                i4++;
                okbVar = null;
            }
        }
        return false;
    }

    @Override // qkb
    public final void x(long j, int i, id8 id8Var) {
        ArrayList arrayList;
        int i2 = 0;
        ye9 ye9Var = this.a;
        if (ye9Var != null) {
            if (ye9Var.getParent() instanceof yi3) {
                yi3 yi3Var = (yi3) ye9Var.getParent();
                if (yi3Var.k(j)) {
                    yi3Var.c0.add(id8Var);
                    return;
                } else {
                    id8Var.run();
                    return;
                }
            }
            if (ye9Var.getParent() instanceof qba) {
                qba qbaVar = (qba) ye9Var.getParent();
                dh4 dh4Var = qbaVar.y;
                mba mbaVar = qbaVar.x;
                if (mbaVar != null && (arrayList = mbaVar.c) != null && dh4Var != null) {
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            i2 = -1;
                            break;
                        }
                        jba jbaVar = (jba) arrayList.get(i2);
                        if (jbaVar != null) {
                            TL_stories.StoryReaction storyReaction = jbaVar.c;
                            if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                                TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction;
                                if (tL_storyReactionPublicRepost.story != null && fi3.n(tL_storyReactionPublicRepost.peer_id) == j && tL_storyReactionPublicRepost.story.id == i) {
                                    break;
                                }
                            } else {
                                continue;
                            }
                        }
                        i2++;
                    }
                    if (i2 >= 0) {
                        int K0 = dh4Var.K0();
                        int M0 = dh4Var.M0();
                        if (i2 < K0 || i2 > M0) {
                            dh4Var.g1(i2, am.M(60.0f));
                            ye9Var.post(id8Var);
                            return;
                        }
                    }
                }
                id8Var.run();
                return;
            }
        }
        if (this.d) {
            meb O1 = li7.s1(djc.t0).O1();
            ArrayList arrayList2 = O1.h;
            O1.u(arrayList2);
            Collections.sort(arrayList2, O1.J);
            ru7.f(O1.a).k(ru7.A5, new Object[0]);
        }
        id8Var.run();
    }

    public ueb(kz8 kz8Var) {
        this.c = new int[2];
        this.b = kz8Var;
        this.a = null;
    }
}
