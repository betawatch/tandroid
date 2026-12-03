// default package

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ecb implements cib {
    public final lc9 a;
    public final vw8 b;
    public final int[] c;
    public final boolean d;
    public dcb e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public ecb(lc9 lc9Var, boolean z) {
        this.c = new int[2];
        this.a = lc9Var;
        this.d = z;
        this.b = null;
    }

    public static ecb a(lc9 lc9Var) {
        return new ecb(lc9Var, false);
    }

    @Override // cib
    public final void C(long j, int i, va8 va8Var) {
        ArrayList arrayList;
        int i2 = 0;
        lc9 lc9Var = this.a;
        if (lc9Var != null) {
            if (lc9Var.getParent() instanceof ni3) {
                ni3 ni3Var = (ni3) lc9Var.getParent();
                if (ni3Var.k(j)) {
                    ni3Var.c0.add(va8Var);
                    return;
                } else {
                    va8Var.run();
                    return;
                }
            }
            if (lc9Var.getParent() instanceof j9a) {
                j9a j9aVar = (j9a) lc9Var.getParent();
                lg4 lg4Var = j9aVar.y;
                f9a f9aVar = j9aVar.x;
                if (f9aVar != null && (arrayList = f9aVar.c) != null && lg4Var != null) {
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            i2 = -1;
                            break;
                        }
                        c9a c9aVar = (c9a) arrayList.get(i2);
                        if (c9aVar != null) {
                            TL_stories.StoryReaction storyReaction = c9aVar.c;
                            if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                                TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction;
                                if (tL_storyReactionPublicRepost.story != null && uh3.n(tL_storyReactionPublicRepost.peer_id) == j && tL_storyReactionPublicRepost.story.id == i) {
                                    break;
                                }
                            } else {
                                continue;
                            }
                        }
                        i2++;
                    }
                    if (i2 >= 0) {
                        int K0 = lg4Var.K0();
                        int M0 = lg4Var.M0();
                        if (i2 < K0 || i2 > M0) {
                            lg4Var.g1(i2, ol.M(60.0f));
                            lc9Var.post(va8Var);
                            return;
                        }
                    }
                }
                va8Var.run();
                return;
            }
        }
        if (this.d) {
            wbb O1 = yg7.s1(xgc.t0).O1();
            ArrayList arrayList2 = O1.h;
            O1.u(arrayList2);
            Collections.sort(arrayList2, O1.J);
            ds7.f(O1.a).k(ds7.y5, new Object[0]);
        }
        va8Var.run();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(dib dibVar) {
        View view = dibVar.g;
        if (view == 0) {
            return;
        }
        if (view instanceof ccb) {
            ((ccb) view).b(this.c);
            dibVar.h = r1[0];
            dibVar.i = r1[1] - this.s;
            return;
        }
        if (view instanceof pm0) {
            dibVar.h = ((pm0) view).f3;
            dibVar.i = (view.getMeasuredHeight() - dibVar.g.getPaddingBottom()) - this.s;
        } else {
            dibVar.h = view.getPaddingTop();
            dibVar.i = (dibVar.g.getMeasuredHeight() - dibVar.g.getPaddingBottom()) - this.s;
        }
    }

    @Override // cib
    public final void j(boolean z) {
        dcb dcbVar = this.e;
        if (dcbVar != null) {
            dcbVar.j(z);
        }
    }

    @Override // cib
    public final boolean m(long j, int i, int i2, int i3, dib dibVar) {
        aib aibVar = null;
        dibVar.a = null;
        dibVar.b = null;
        dibVar.c = null;
        dibVar.e = null;
        lc9 lc9Var = this.a;
        ni3 ni3Var = (lc9Var == null || !(lc9Var.getParent() instanceof ni3)) ? null : (ni3) lc9Var.getParent();
        ViewGroup viewGroup = (ni3Var == null || ni3Var.g()) ? lc9Var : ni3Var.r;
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        }
        if (viewGroup != null) {
            int i4 = 0;
            while (i4 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt instanceof mi3) {
                    mi3 mi3Var = (mi3) childAt;
                    if (mi3Var.F == j) {
                        dibVar.a = childAt;
                        dibVar.b = mi3Var.r;
                        dibVar.m = mi3Var.P;
                        dibVar.d = mi3Var.S;
                        ni3 ni3Var2 = (ni3) mi3Var.getParent().getParent();
                        dibVar.g = ni3Var2;
                        dibVar.i = 0.0f;
                        dibVar.h = 0.0f;
                        dibVar.k = 1.0f;
                        if (mi3Var.H && ni3Var2.g()) {
                            dibVar.f = new woa(new Path(), (byte) 17);
                            return true;
                        }
                        dibVar.f = aibVar;
                        return true;
                    }
                } else if (childAt instanceof mh3) {
                    mh3 mh3Var = (mh3) childAt;
                    ImageReceiver imageReceiver = mh3Var.Z1;
                    eh3 eh3Var = mh3Var.v0;
                    long dialogId = mh3Var.getDialogId();
                    boolean z = this.d;
                    if ((dialogId == j && !z) || (z && mh3Var.X())) {
                        dibVar.a = childAt;
                        dibVar.m = eh3Var;
                        dibVar.b = imageReceiver;
                        dibVar.g = (View) mh3Var.getParent();
                        if (z) {
                            dibVar.l = imageReceiver;
                            boolean z2 = eh3Var.w;
                        }
                        dibVar.k = 1.0f;
                        b(dibVar);
                        return true;
                    }
                } else if (childAt instanceof ld2) {
                    ld2 ld2Var = (ld2) childAt;
                    if (ld2Var.getMessageObject().e1() == i) {
                        dibVar.a = childAt;
                        if (i3 == 1 || i3 == 2) {
                            dibVar.c = ld2Var.getPhotoImage();
                        } else {
                            dibVar.c = ld2Var.W7;
                        }
                        dibVar.g = (View) ld2Var.getParent();
                        dibVar.k = 1.0f;
                        b(dibVar);
                        return true;
                    }
                } else if (childAt instanceof em1) {
                    em1 em1Var = (em1) childAt;
                    if (em1Var.getMessageObject().e1() == i) {
                        dibVar.a = childAt;
                        if (em1Var.getMessageObject().k.media.storyItem.noforwards) {
                            dibVar.b = em1Var.getPhotoImage();
                        } else {
                            dibVar.c = em1Var.getPhotoImage();
                        }
                        dibVar.g = (View) em1Var.getParent();
                        dibVar.k = 1.0f;
                        b(dibVar);
                        return true;
                    }
                } else if ((childAt instanceof xoa) && lc9Var != null) {
                    xoa xoaVar = (xoa) childAt;
                    s87 messageObject = xoaVar.getMessageObject();
                    if ((xoaVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.w4() && messageObject.e1() == i2 && messageObject.l.dialogId == j)) {
                        sb9 fastScroll = lc9Var.getFastScroll();
                        int[] iArr = new int[2];
                        if (fastScroll != null) {
                            fastScroll.getLocationInWindow(iArr);
                        }
                        dibVar.a = childAt;
                        dibVar.c = xoaVar.c;
                        dibVar.e = new n98((Object) xoaVar, (Object) fastScroll, (Object) iArr, (byte) 15);
                        dibVar.g = (View) xoaVar.getParent();
                        dibVar.k = 1.0f;
                        b(dibVar);
                        return true;
                    }
                } else if (childAt instanceof ugc) {
                    ugc ugcVar = (ugc) childAt;
                    if (ugcVar.getDialogId() == j) {
                        jc0 jc0Var = ugcVar.a;
                        dibVar.a = jc0Var;
                        dibVar.m = ugcVar.U;
                        dibVar.b = jc0Var.getImageReceiver();
                        dibVar.g = (View) ugcVar.getParent();
                        dibVar.k = 1.0f;
                        b(dibVar);
                        return true;
                    }
                } else if (childAt instanceof m89) {
                    m89 m89Var = (m89) childAt;
                    af0 af0Var = m89Var.h;
                    if (m89Var.E != j) {
                        continue;
                    } else {
                        boolean z3 = (af0Var == null || af0Var.getImageReceiver() == null || af0Var.getImageReceiver().T == null) ? false : true;
                        if (m89Var.n == i2 && z3) {
                            dibVar.a = af0Var;
                            dibVar.c = af0Var.getImageReceiver();
                            dibVar.g = (View) m89Var.getParent();
                            float alphaInternal = m89Var.getAlphaInternal() * m89Var.getAlpha();
                            dibVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                dibVar.j = paint;
                                paint.setColor(wtb.v0(wtb.h5, m89Var.getResourcesProvider()));
                            }
                            b(dibVar);
                            return true;
                        }
                        if (!z3) {
                            l89 l89Var = m89Var.c;
                            dibVar.a = l89Var;
                            dibVar.m = m89Var.F;
                            dibVar.b = l89Var.getImageReceiver();
                            dibVar.g = (View) m89Var.getParent();
                            float alphaInternal2 = m89Var.getAlphaInternal() * m89Var.getAlpha();
                            dibVar.k = alphaInternal2;
                            if (alphaInternal2 < 1.0f) {
                                Paint paint2 = new Paint(1);
                                dibVar.j = paint2;
                                paint2.setColor(wtb.v0(wtb.h5, m89Var.getResourcesProvider()));
                            }
                            b(dibVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof k09) {
                    k09 k09Var = (k09) childAt;
                    if (k09Var.getDialogId() == j) {
                        dibVar.a = k09Var;
                        dibVar.m = k09Var.w0;
                        dibVar.b = k09Var.r;
                        dibVar.g = (View) k09Var.getParent();
                        dibVar.k = 1.0f;
                        b(dibVar);
                        return true;
                    }
                } else if (childAt instanceof r7b) {
                    r7b r7bVar = (r7b) childAt;
                    if (r7bVar.getPostInfo().b() == i2) {
                        dibVar.a = r7bVar.getImageView();
                        dibVar.m = r7bVar.getStoryAvatarParams();
                        dibVar.c = r7bVar.getImageView().getImageReceiver();
                        dibVar.g = (View) r7bVar.getParent();
                        dibVar.k = 1.0f;
                        b(dibVar);
                        return true;
                    }
                } else if (childAt instanceof kn6) {
                    kn6 kn6Var = (kn6) childAt;
                    if (kn6Var.getStoryItem() != null && kn6Var.getStoryItem().dialogId == j && kn6Var.getStoryItem().messageId == i) {
                        dibVar.a = kn6Var.getAvatarImageView();
                        dibVar.m = kn6Var.getStoryAvatarParams();
                        dibVar.b = kn6Var.getAvatarImageView().getImageReceiver();
                        dibVar.g = (View) kn6Var.getParent();
                        dibVar.k = 1.0f;
                        b(dibVar);
                        return true;
                    }
                } else {
                    continue;
                }
                i4++;
                aibVar = null;
            }
        }
        return false;
    }

    public ecb(vw8 vw8Var) {
        this.c = new int[2];
        this.b = vw8Var;
        this.a = null;
    }
}
