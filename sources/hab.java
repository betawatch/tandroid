// default package

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class hab implements fgb {
    public final ra9 a;
    public final bv8 b;
    public final int[] c;
    public final boolean d;
    public gab e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public hab(ra9 ra9Var, boolean z) {
        this.c = new int[2];
        this.a = ra9Var;
        this.d = z;
        this.b = null;
    }

    public static hab a(ra9 ra9Var) {
        return new hab(ra9Var, false);
    }

    @Override // fgb
    public final void D(long j, int i, c98 c98Var) {
        ArrayList arrayList;
        int i2 = 0;
        ra9 ra9Var = this.a;
        if (ra9Var != null) {
            if (ra9Var.getParent() instanceof bh3) {
                bh3 bh3Var = (bh3) ra9Var.getParent();
                if (bh3Var.k(j)) {
                    bh3Var.c0.add(c98Var);
                    return;
                } else {
                    c98Var.run();
                    return;
                }
            }
            if (ra9Var.getParent() instanceof r7a) {
                r7a r7aVar = (r7a) ra9Var.getParent();
                ve4 ve4Var = r7aVar.y;
                n7a n7aVar = r7aVar.x;
                if (n7aVar != null && (arrayList = n7aVar.c) != null && ve4Var != null) {
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            i2 = -1;
                            break;
                        }
                        k7a k7aVar = (k7a) arrayList.get(i2);
                        if (k7aVar != null) {
                            TL_stories.StoryReaction storyReaction = k7aVar.c;
                            if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                                TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction;
                                if (tL_storyReactionPublicRepost.story != null && ig3.n(tL_storyReactionPublicRepost.peer_id) == j && tL_storyReactionPublicRepost.story.id == i) {
                                    break;
                                }
                            } else {
                                continue;
                            }
                        }
                        i2++;
                    }
                    if (i2 >= 0) {
                        int K0 = ve4Var.K0();
                        int M0 = ve4Var.M0();
                        if (i2 < K0 || i2 > M0) {
                            ve4Var.g1(i2, hl.M(60.0f));
                            ra9Var.post(c98Var);
                            return;
                        }
                    }
                }
                c98Var.run();
                return;
            }
        }
        if (this.d) {
            z9b O1 = ef7.s1(wec.t0).O1();
            ArrayList arrayList2 = O1.h;
            O1.u(arrayList2);
            Collections.sort(arrayList2, O1.J);
            lq7.f(O1.a).k(lq7.y5, new Object[0]);
        }
        c98Var.run();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(ggb ggbVar) {
        View view = ggbVar.g;
        if (view == 0) {
            return;
        }
        if (view instanceof fab) {
            ((fab) view).b(this.c);
            ggbVar.h = r1[0];
            ggbVar.i = r1[1] - this.s;
            return;
        }
        if (view instanceof sl0) {
            ggbVar.h = ((sl0) view).f3;
            ggbVar.i = (view.getMeasuredHeight() - ggbVar.g.getPaddingBottom()) - this.s;
        } else {
            ggbVar.h = view.getPaddingTop();
            ggbVar.i = (ggbVar.g.getMeasuredHeight() - ggbVar.g.getPaddingBottom()) - this.s;
        }
    }

    @Override // fgb
    public final void j(boolean z) {
        gab gabVar = this.e;
        if (gabVar != null) {
            gabVar.j(z);
        }
    }

    @Override // fgb
    public final boolean l(long j, int i, int i2, int i3, ggb ggbVar) {
        dgb dgbVar = null;
        ggbVar.a = null;
        ggbVar.b = null;
        ggbVar.c = null;
        ggbVar.e = null;
        ra9 ra9Var = this.a;
        bh3 bh3Var = (ra9Var == null || !(ra9Var.getParent() instanceof bh3)) ? null : (bh3) ra9Var.getParent();
        ViewGroup viewGroup = (bh3Var == null || bh3Var.g()) ? ra9Var : bh3Var.r;
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        }
        if (viewGroup != null) {
            int i4 = 0;
            while (i4 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt instanceof ah3) {
                    ah3 ah3Var = (ah3) childAt;
                    if (ah3Var.F == j) {
                        ggbVar.a = childAt;
                        ggbVar.b = ah3Var.r;
                        ggbVar.m = ah3Var.P;
                        ggbVar.d = ah3Var.S;
                        bh3 bh3Var2 = (bh3) ah3Var.getParent().getParent();
                        ggbVar.g = bh3Var2;
                        ggbVar.i = 0.0f;
                        ggbVar.h = 0.0f;
                        ggbVar.k = 1.0f;
                        if (ah3Var.H && bh3Var2.g()) {
                            ggbVar.f = new bna(new Path(), (byte) 17);
                            return true;
                        }
                        ggbVar.f = dgbVar;
                        return true;
                    }
                } else if (childAt instanceof ag3) {
                    ag3 ag3Var = (ag3) childAt;
                    ImageReceiver imageReceiver = ag3Var.Z1;
                    sf3 sf3Var = ag3Var.v0;
                    long dialogId = ag3Var.getDialogId();
                    boolean z = this.d;
                    if ((dialogId == j && !z) || (z && ag3Var.W())) {
                        ggbVar.a = childAt;
                        ggbVar.m = sf3Var;
                        ggbVar.b = imageReceiver;
                        ggbVar.g = (View) ag3Var.getParent();
                        if (z) {
                            ggbVar.l = imageReceiver;
                            boolean z2 = sf3Var.w;
                        }
                        ggbVar.k = 1.0f;
                        b(ggbVar);
                        return true;
                    }
                } else if (childAt instanceof fc2) {
                    fc2 fc2Var = (fc2) childAt;
                    if (fc2Var.getMessageObject().e1() == i) {
                        ggbVar.a = childAt;
                        if (i3 == 1 || i3 == 2) {
                            ggbVar.c = fc2Var.getPhotoImage();
                        } else {
                            ggbVar.c = fc2Var.T7;
                        }
                        ggbVar.g = (View) fc2Var.getParent();
                        ggbVar.k = 1.0f;
                        b(ggbVar);
                        return true;
                    }
                } else if (childAt instanceof fl1) {
                    fl1 fl1Var = (fl1) childAt;
                    if (fl1Var.getMessageObject().e1() == i) {
                        ggbVar.a = childAt;
                        if (fl1Var.getMessageObject().k.media.storyItem.noforwards) {
                            ggbVar.b = fl1Var.getPhotoImage();
                        } else {
                            ggbVar.c = fl1Var.getPhotoImage();
                        }
                        ggbVar.g = (View) fl1Var.getParent();
                        ggbVar.k = 1.0f;
                        b(ggbVar);
                        return true;
                    }
                } else if ((childAt instanceof cna) && ra9Var != null) {
                    cna cnaVar = (cna) childAt;
                    a77 messageObject = cnaVar.getMessageObject();
                    if ((cnaVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.w4() && messageObject.e1() == i2 && messageObject.l.dialogId == j)) {
                        y99 fastScroll = ra9Var.getFastScroll();
                        int[] iArr = new int[2];
                        if (fastScroll != null) {
                            fastScroll.getLocationInWindow(iArr);
                        }
                        ggbVar.a = childAt;
                        ggbVar.c = cnaVar.c;
                        ggbVar.e = new u78((Object) cnaVar, (Object) fastScroll, (Object) iArr, (byte) 15);
                        ggbVar.g = (View) cnaVar.getParent();
                        ggbVar.k = 1.0f;
                        b(ggbVar);
                        return true;
                    }
                } else if (childAt instanceof tec) {
                    tec tecVar = (tec) childAt;
                    if (tecVar.getDialogId() == j) {
                        mb0 mb0Var = tecVar.a;
                        ggbVar.a = mb0Var;
                        ggbVar.m = tecVar.U;
                        ggbVar.b = mb0Var.getImageReceiver();
                        ggbVar.g = (View) tecVar.getParent();
                        ggbVar.k = 1.0f;
                        b(ggbVar);
                        return true;
                    }
                } else if (childAt instanceof s69) {
                    s69 s69Var = (s69) childAt;
                    de0 de0Var = s69Var.h;
                    if (s69Var.E != j) {
                        continue;
                    } else {
                        boolean z3 = (de0Var == null || de0Var.getImageReceiver() == null || de0Var.getImageReceiver().T == null) ? false : true;
                        if (s69Var.n == i2 && z3) {
                            ggbVar.a = de0Var;
                            ggbVar.c = de0Var.getImageReceiver();
                            ggbVar.g = (View) s69Var.getParent();
                            float alphaInternal = s69Var.getAlphaInternal() * s69Var.getAlpha();
                            ggbVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                ggbVar.j = paint;
                                paint.setColor(xrb.v0(xrb.h5, s69Var.getResourcesProvider()));
                            }
                            b(ggbVar);
                            return true;
                        }
                        if (!z3) {
                            r69 r69Var = s69Var.c;
                            ggbVar.a = r69Var;
                            ggbVar.m = s69Var.F;
                            ggbVar.b = r69Var.getImageReceiver();
                            ggbVar.g = (View) s69Var.getParent();
                            float alphaInternal2 = s69Var.getAlphaInternal() * s69Var.getAlpha();
                            ggbVar.k = alphaInternal2;
                            if (alphaInternal2 < 1.0f) {
                                Paint paint2 = new Paint(1);
                                ggbVar.j = paint2;
                                paint2.setColor(xrb.v0(xrb.h5, s69Var.getResourcesProvider()));
                            }
                            b(ggbVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof qy8) {
                    qy8 qy8Var = (qy8) childAt;
                    if (qy8Var.getDialogId() == j) {
                        ggbVar.a = qy8Var;
                        ggbVar.m = qy8Var.w0;
                        ggbVar.b = qy8Var.r;
                        ggbVar.g = (View) qy8Var.getParent();
                        ggbVar.k = 1.0f;
                        b(ggbVar);
                        return true;
                    }
                } else if (childAt instanceof t5b) {
                    t5b t5bVar = (t5b) childAt;
                    if (t5bVar.getPostInfo().b() == i2) {
                        ggbVar.a = t5bVar.getImageView();
                        ggbVar.m = t5bVar.getStoryAvatarParams();
                        ggbVar.c = t5bVar.getImageView().getImageReceiver();
                        ggbVar.g = (View) t5bVar.getParent();
                        ggbVar.k = 1.0f;
                        b(ggbVar);
                        return true;
                    }
                } else if (childAt instanceof ul6) {
                    ul6 ul6Var = (ul6) childAt;
                    if (ul6Var.getStoryItem() != null && ul6Var.getStoryItem().dialogId == j && ul6Var.getStoryItem().messageId == i) {
                        ggbVar.a = ul6Var.getAvatarImageView();
                        ggbVar.m = ul6Var.getStoryAvatarParams();
                        ggbVar.b = ul6Var.getAvatarImageView().getImageReceiver();
                        ggbVar.g = (View) ul6Var.getParent();
                        ggbVar.k = 1.0f;
                        b(ggbVar);
                        return true;
                    }
                } else {
                    continue;
                }
                i4++;
                dgbVar = null;
            }
        }
        return false;
    }

    public hab(bv8 bv8Var) {
        this.c = new int[2];
        this.b = bv8Var;
        this.a = null;
    }
}
