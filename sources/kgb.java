// default package

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class kgb implements mmb {
    public final eg9 a;
    public final p09 b;
    public final int[] c;
    public final boolean d;
    public jgb e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public kgb(eg9 eg9Var, boolean z) {
        this.c = new int[2];
        this.a = eg9Var;
        this.d = z;
        this.b = null;
    }

    public static kgb a(eg9 eg9Var) {
        return new kgb(eg9Var, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(nmb nmbVar) {
        View view = nmbVar.g;
        if (view == 0) {
            return;
        }
        if (view instanceof igb) {
            ((igb) view).b(this.c);
            nmbVar.h = r1[0];
            nmbVar.i = r1[1] - this.s;
            return;
        }
        if (view instanceof bn0) {
            nmbVar.h = ((bn0) view).g3;
            nmbVar.i = (view.getMeasuredHeight() - nmbVar.g.getPaddingBottom()) - this.s;
        } else {
            nmbVar.h = view.getPaddingTop();
            nmbVar.i = (nmbVar.g.getMeasuredHeight() - nmbVar.g.getPaddingBottom()) - this.s;
        }
    }

    @Override // mmb
    public final void i(boolean z) {
        jgb jgbVar = this.e;
        if (jgbVar != null) {
            jgbVar.i(z);
        }
    }

    @Override // mmb
    public final void j0(long j, int i, oe8 oe8Var) {
        ArrayList arrayList;
        int i2 = 0;
        eg9 eg9Var = this.a;
        if (eg9Var != null) {
            if (eg9Var.getParent() instanceof lj3) {
                lj3 lj3Var = (lj3) eg9Var.getParent();
                if (lj3Var.k(j)) {
                    lj3Var.c0.add(oe8Var);
                    return;
                } else {
                    oe8Var.run();
                    return;
                }
            }
            if (eg9Var.getParent() instanceof yca) {
                yca ycaVar = (yca) eg9Var.getParent();
                th4 th4Var = ycaVar.y;
                uca ucaVar = ycaVar.x;
                if (ucaVar != null && (arrayList = ucaVar.c) != null && th4Var != null) {
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            i2 = -1;
                            break;
                        }
                        rca rcaVar = (rca) arrayList.get(i2);
                        if (rcaVar != null) {
                            TL_stories.StoryReaction storyReaction = rcaVar.c;
                            if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                                TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction;
                                if (tL_storyReactionPublicRepost.story != null && si3.n(tL_storyReactionPublicRepost.peer_id) == j && tL_storyReactionPublicRepost.story.id == i) {
                                    break;
                                }
                            } else {
                                continue;
                            }
                        }
                        i2++;
                    }
                    if (i2 >= 0) {
                        int K0 = th4Var.K0();
                        int M0 = th4Var.M0();
                        if (i2 < K0 || i2 > M0) {
                            th4Var.g1(i2, bm.M(60.0f));
                            eg9Var.post(oe8Var);
                            return;
                        }
                    }
                }
                oe8Var.run();
                return;
            }
        }
        if (this.d) {
            cgb O1 = mj7.s1(glc.t0).O1();
            ArrayList arrayList2 = O1.h;
            O1.u(arrayList2);
            Collections.sort(arrayList2, O1.J);
            sv7.f(O1.a).k(sv7.A5, new Object[0]);
        }
        oe8Var.run();
    }

    @Override // mmb
    public final boolean w(long j, int i, int i2, int i3, nmb nmbVar) {
        kmb kmbVar = null;
        nmbVar.a = null;
        nmbVar.b = null;
        nmbVar.c = null;
        nmbVar.e = null;
        eg9 eg9Var = this.a;
        lj3 lj3Var = (eg9Var == null || !(eg9Var.getParent() instanceof lj3)) ? null : (lj3) eg9Var.getParent();
        ViewGroup viewGroup = (lj3Var == null || lj3Var.g()) ? eg9Var : lj3Var.r;
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        }
        if (viewGroup != null) {
            int i4 = 0;
            while (i4 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt instanceof kj3) {
                    kj3 kj3Var = (kj3) childAt;
                    if (kj3Var.F == j) {
                        nmbVar.a = childAt;
                        nmbVar.b = kj3Var.r;
                        nmbVar.m = kj3Var.P;
                        nmbVar.d = kj3Var.S;
                        lj3 lj3Var2 = (lj3) kj3Var.getParent().getParent();
                        nmbVar.g = lj3Var2;
                        nmbVar.i = 0.0f;
                        nmbVar.h = 0.0f;
                        nmbVar.k = 1.0f;
                        if (kj3Var.H && lj3Var2.g()) {
                            nmbVar.f = new npa(new Path(), (byte) 18);
                            return true;
                        }
                        nmbVar.f = kmbVar;
                        return true;
                    }
                } else if (childAt instanceof ki3) {
                    ki3 ki3Var = (ki3) childAt;
                    ImageReceiver imageReceiver = ki3Var.Y1;
                    ci3 ci3Var = ki3Var.u0;
                    long dialogId = ki3Var.getDialogId();
                    boolean z = this.d;
                    if ((dialogId == j && !z) || (z && ki3Var.V())) {
                        nmbVar.a = childAt;
                        nmbVar.m = ci3Var;
                        nmbVar.b = imageReceiver;
                        nmbVar.g = (View) ki3Var.getParent();
                        if (z) {
                            nmbVar.l = imageReceiver;
                            boolean z2 = ci3Var.w;
                        }
                        nmbVar.k = 1.0f;
                        b(nmbVar);
                        return true;
                    }
                } else if (childAt instanceof yd2) {
                    yd2 yd2Var = (yd2) childAt;
                    if (yd2Var.getMessageObject().f1() == i) {
                        nmbVar.a = childAt;
                        if (i3 == 1 || i3 == 2) {
                            nmbVar.c = yd2Var.getPhotoImage();
                        } else {
                            nmbVar.c = yd2Var.Y7;
                        }
                        nmbVar.g = (View) yd2Var.getParent();
                        nmbVar.k = 1.0f;
                        b(nmbVar);
                        return true;
                    }
                } else if (childAt instanceof lm1) {
                    lm1 lm1Var = (lm1) childAt;
                    if (lm1Var.getMessageObject().f1() == i) {
                        nmbVar.a = childAt;
                        if (lm1Var.getMessageObject().k.media.storyItem.noforwards) {
                            nmbVar.b = lm1Var.getPhotoImage();
                        } else {
                            nmbVar.c = lm1Var.getPhotoImage();
                        }
                        nmbVar.g = (View) lm1Var.getParent();
                        nmbVar.k = 1.0f;
                        b(nmbVar);
                        return true;
                    }
                } else if ((childAt instanceof usa) && eg9Var != null) {
                    usa usaVar = (usa) childAt;
                    bb7 messageObject = usaVar.getMessageObject();
                    if ((usaVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.y4() && messageObject.f1() == i2 && messageObject.l.dialogId == j)) {
                        lf9 fastScroll = eg9Var.getFastScroll();
                        int[] iArr = new int[2];
                        if (fastScroll != null) {
                            fastScroll.getLocationInWindow(iArr);
                        }
                        nmbVar.a = childAt;
                        nmbVar.c = usaVar.c;
                        nmbVar.e = new fd8((Object) usaVar, (Object) fastScroll, (Object) iArr, (byte) 15);
                        nmbVar.g = (View) usaVar.getParent();
                        nmbVar.k = 1.0f;
                        b(nmbVar);
                        return true;
                    }
                } else if (childAt instanceof clc) {
                    clc clcVar = (clc) childAt;
                    if (clcVar.getDialogId() == j) {
                        vc0 vc0Var = clcVar.a;
                        nmbVar.a = vc0Var;
                        nmbVar.m = clcVar.U;
                        nmbVar.b = vc0Var.getImageReceiver();
                        nmbVar.g = (View) clcVar.getParent();
                        nmbVar.k = 1.0f;
                        b(nmbVar);
                        return true;
                    }
                } else if (childAt instanceof gc9) {
                    gc9 gc9Var = (gc9) childAt;
                    mf0 mf0Var = gc9Var.h;
                    if (gc9Var.E != j) {
                        continue;
                    } else {
                        boolean z3 = (mf0Var == null || mf0Var.getImageReceiver() == null || mf0Var.getImageReceiver().T == null) ? false : true;
                        if (gc9Var.n == i2 && z3) {
                            nmbVar.a = mf0Var;
                            nmbVar.c = mf0Var.getImageReceiver();
                            nmbVar.g = (View) gc9Var.getParent();
                            float alphaInternal = gc9Var.getAlphaInternal() * gc9Var.getAlpha();
                            nmbVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                nmbVar.j = paint;
                                paint.setColor(eyb.u0(eyb.b5, gc9Var.getResourcesProvider()));
                            }
                            b(nmbVar);
                            return true;
                        }
                        if (!z3) {
                            fc9 fc9Var = gc9Var.c;
                            nmbVar.a = fc9Var;
                            nmbVar.m = gc9Var.F;
                            nmbVar.b = fc9Var.getImageReceiver();
                            nmbVar.g = (View) gc9Var.getParent();
                            float alphaInternal2 = gc9Var.getAlphaInternal() * gc9Var.getAlpha();
                            nmbVar.k = alphaInternal2;
                            if (alphaInternal2 < 1.0f) {
                                Paint paint2 = new Paint(1);
                                nmbVar.j = paint2;
                                paint2.setColor(eyb.u0(eyb.b5, gc9Var.getResourcesProvider()));
                            }
                            b(nmbVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof h49) {
                    h49 h49Var = (h49) childAt;
                    if (h49Var.getDialogId() == j) {
                        nmbVar.a = h49Var;
                        nmbVar.m = h49Var.v0;
                        nmbVar.b = h49Var.n;
                        nmbVar.g = (View) h49Var.getParent();
                        nmbVar.k = 1.0f;
                        b(nmbVar);
                        return true;
                    }
                } else if (childAt instanceof wbb) {
                    wbb wbbVar = (wbb) childAt;
                    if (wbbVar.getPostInfo().b() == i2) {
                        nmbVar.a = wbbVar.getImageView();
                        nmbVar.m = wbbVar.getStoryAvatarParams();
                        nmbVar.c = wbbVar.getImageView().getImageReceiver();
                        nmbVar.g = (View) wbbVar.getParent();
                        nmbVar.k = 1.0f;
                        b(nmbVar);
                        return true;
                    }
                } else if (childAt instanceof fq6) {
                    fq6 fq6Var = (fq6) childAt;
                    if (fq6Var.getStoryItem() != null && fq6Var.getStoryItem().dialogId == j && fq6Var.getStoryItem().messageId == i) {
                        nmbVar.a = fq6Var.getAvatarImageView();
                        nmbVar.m = fq6Var.getStoryAvatarParams();
                        nmbVar.b = fq6Var.getAvatarImageView().getImageReceiver();
                        nmbVar.g = (View) fq6Var.getParent();
                        nmbVar.k = 1.0f;
                        b(nmbVar);
                        return true;
                    }
                } else {
                    continue;
                }
                i4++;
                kmbVar = null;
            }
        }
        return false;
    }

    public kgb(p09 p09Var) {
        this.c = new int[2];
        this.b = p09Var;
        this.a = null;
    }
}
