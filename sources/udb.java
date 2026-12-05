// default package

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class udb implements qjb {
    public final td9 a;
    public final cy8 b;
    public final int[] c;
    public final boolean d;
    public tdb e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public udb(td9 td9Var, boolean z) {
        this.c = new int[2];
        this.a = td9Var;
        this.d = z;
        this.b = null;
    }

    public static udb a(td9 td9Var) {
        return new udb(td9Var, false);
    }

    @Override // qjb
    public final void B(long j, int i, gc8 gc8Var) {
        ArrayList arrayList;
        int i2 = 0;
        td9 td9Var = this.a;
        if (td9Var != null) {
            if (td9Var.getParent() instanceof ni3) {
                ni3 ni3Var = (ni3) td9Var.getParent();
                if (ni3Var.k(j)) {
                    ni3Var.c0.add(gc8Var);
                    return;
                } else {
                    gc8Var.run();
                    return;
                }
            }
            if (td9Var.getParent() instanceof raa) {
                raa raaVar = (raa) td9Var.getParent();
                wg4 wg4Var = raaVar.y;
                naa naaVar = raaVar.x;
                if (naaVar != null && (arrayList = naaVar.c) != null && wg4Var != null) {
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            i2 = -1;
                            break;
                        }
                        kaa kaaVar = (kaa) arrayList.get(i2);
                        if (kaaVar != null) {
                            TL_stories.StoryReaction storyReaction = kaaVar.c;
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
                        int K0 = wg4Var.K0();
                        int M0 = wg4Var.M0();
                        if (i2 < K0 || i2 > M0) {
                            wg4Var.g1(i2, pl.M(60.0f));
                            td9Var.post(gc8Var);
                            return;
                        }
                    }
                }
                gc8Var.run();
                return;
            }
        }
        if (this.d) {
            mdb O1 = kh7.s1(nic.t0).O1();
            ArrayList arrayList2 = O1.h;
            O1.u(arrayList2);
            Collections.sort(arrayList2, O1.J);
            rt7.f(O1.a).k(rt7.A5, new Object[0]);
        }
        gc8Var.run();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(rjb rjbVar) {
        View view = rjbVar.g;
        if (view == 0) {
            return;
        }
        if (view instanceof sdb) {
            ((sdb) view).b(this.c);
            rjbVar.h = r1[0];
            rjbVar.i = r1[1] - this.s;
            return;
        }
        if (view instanceof qm0) {
            rjbVar.h = ((qm0) view).f3;
            rjbVar.i = (view.getMeasuredHeight() - rjbVar.g.getPaddingBottom()) - this.s;
        } else {
            rjbVar.h = view.getPaddingTop();
            rjbVar.i = (rjbVar.g.getMeasuredHeight() - rjbVar.g.getPaddingBottom()) - this.s;
        }
    }

    @Override // qjb
    public final void i(boolean z) {
        tdb tdbVar = this.e;
        if (tdbVar != null) {
            tdbVar.i(z);
        }
    }

    @Override // qjb
    public final boolean m(long j, int i, int i2, int i3, rjb rjbVar) {
        ojb ojbVar = null;
        rjbVar.a = null;
        rjbVar.b = null;
        rjbVar.c = null;
        rjbVar.e = null;
        td9 td9Var = this.a;
        ni3 ni3Var = (td9Var == null || !(td9Var.getParent() instanceof ni3)) ? null : (ni3) td9Var.getParent();
        ViewGroup viewGroup = (ni3Var == null || ni3Var.g()) ? td9Var : ni3Var.r;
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
                        rjbVar.a = childAt;
                        rjbVar.b = mi3Var.r;
                        rjbVar.m = mi3Var.P;
                        rjbVar.d = mi3Var.S;
                        ni3 ni3Var2 = (ni3) mi3Var.getParent().getParent();
                        rjbVar.g = ni3Var2;
                        rjbVar.i = 0.0f;
                        rjbVar.h = 0.0f;
                        rjbVar.k = 1.0f;
                        if (mi3Var.H && ni3Var2.g()) {
                            rjbVar.f = new eqa(new Path(), (byte) 17);
                            return true;
                        }
                        rjbVar.f = ojbVar;
                        return true;
                    }
                } else if (childAt instanceof mh3) {
                    mh3 mh3Var = (mh3) childAt;
                    ImageReceiver imageReceiver = mh3Var.Z1;
                    eh3 eh3Var = mh3Var.v0;
                    long dialogId = mh3Var.getDialogId();
                    boolean z = this.d;
                    if ((dialogId == j && !z) || (z && mh3Var.V())) {
                        rjbVar.a = childAt;
                        rjbVar.m = eh3Var;
                        rjbVar.b = imageReceiver;
                        rjbVar.g = (View) mh3Var.getParent();
                        if (z) {
                            rjbVar.l = imageReceiver;
                            boolean z2 = eh3Var.w;
                        }
                        rjbVar.k = 1.0f;
                        b(rjbVar);
                        return true;
                    }
                } else if (childAt instanceof ld2) {
                    ld2 ld2Var = (ld2) childAt;
                    if (ld2Var.getMessageObject().f1() == i) {
                        rjbVar.a = childAt;
                        if (i3 == 1 || i3 == 2) {
                            rjbVar.c = ld2Var.getPhotoImage();
                        } else {
                            rjbVar.c = ld2Var.W7;
                        }
                        rjbVar.g = (View) ld2Var.getParent();
                        rjbVar.k = 1.0f;
                        b(rjbVar);
                        return true;
                    }
                } else if (childAt instanceof em1) {
                    em1 em1Var = (em1) childAt;
                    if (em1Var.getMessageObject().f1() == i) {
                        rjbVar.a = childAt;
                        if (em1Var.getMessageObject().k.media.storyItem.noforwards) {
                            rjbVar.b = em1Var.getPhotoImage();
                        } else {
                            rjbVar.c = em1Var.getPhotoImage();
                        }
                        rjbVar.g = (View) em1Var.getParent();
                        rjbVar.k = 1.0f;
                        b(rjbVar);
                        return true;
                    }
                } else if ((childAt instanceof fqa) && td9Var != null) {
                    fqa fqaVar = (fqa) childAt;
                    e97 messageObject = fqaVar.getMessageObject();
                    if ((fqaVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.x4() && messageObject.f1() == i2 && messageObject.l.dialogId == j)) {
                        ad9 fastScroll = td9Var.getFastScroll();
                        int[] iArr = new int[2];
                        if (fastScroll != null) {
                            fastScroll.getLocationInWindow(iArr);
                        }
                        rjbVar.a = childAt;
                        rjbVar.c = fqaVar.c;
                        rjbVar.e = new wa8((Object) fqaVar, (Object) fastScroll, (Object) iArr, (byte) 15);
                        rjbVar.g = (View) fqaVar.getParent();
                        rjbVar.k = 1.0f;
                        b(rjbVar);
                        return true;
                    }
                } else if (childAt instanceof kic) {
                    kic kicVar = (kic) childAt;
                    if (kicVar.getDialogId() == j) {
                        kc0 kc0Var = kicVar.a;
                        rjbVar.a = kc0Var;
                        rjbVar.m = kicVar.U;
                        rjbVar.b = kc0Var.getImageReceiver();
                        rjbVar.g = (View) kicVar.getParent();
                        rjbVar.k = 1.0f;
                        b(rjbVar);
                        return true;
                    }
                } else if (childAt instanceof w99) {
                    w99 w99Var = (w99) childAt;
                    bf0 bf0Var = w99Var.h;
                    if (w99Var.E != j) {
                        continue;
                    } else {
                        boolean z3 = (bf0Var == null || bf0Var.getImageReceiver() == null || bf0Var.getImageReceiver().T == null) ? false : true;
                        if (w99Var.n == i2 && z3) {
                            rjbVar.a = bf0Var;
                            rjbVar.c = bf0Var.getImageReceiver();
                            rjbVar.g = (View) w99Var.getParent();
                            float alphaInternal = w99Var.getAlphaInternal() * w99Var.getAlpha();
                            rjbVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                rjbVar.j = paint;
                                paint.setColor(lvb.v0(lvb.h5, w99Var.getResourcesProvider()));
                            }
                            b(rjbVar);
                            return true;
                        }
                        if (!z3) {
                            v99 v99Var = w99Var.c;
                            rjbVar.a = v99Var;
                            rjbVar.m = w99Var.F;
                            rjbVar.b = v99Var.getImageReceiver();
                            rjbVar.g = (View) w99Var.getParent();
                            float alphaInternal2 = w99Var.getAlphaInternal() * w99Var.getAlpha();
                            rjbVar.k = alphaInternal2;
                            if (alphaInternal2 < 1.0f) {
                                Paint paint2 = new Paint(1);
                                rjbVar.j = paint2;
                                paint2.setColor(lvb.v0(lvb.h5, w99Var.getResourcesProvider()));
                            }
                            b(rjbVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof t19) {
                    t19 t19Var = (t19) childAt;
                    if (t19Var.getDialogId() == j) {
                        rjbVar.a = t19Var;
                        rjbVar.m = t19Var.w0;
                        rjbVar.b = t19Var.r;
                        rjbVar.g = (View) t19Var.getParent();
                        rjbVar.k = 1.0f;
                        b(rjbVar);
                        return true;
                    }
                } else if (childAt instanceof f9b) {
                    f9b f9bVar = (f9b) childAt;
                    if (f9bVar.getPostInfo().b() == i2) {
                        rjbVar.a = f9bVar.getImageView();
                        rjbVar.m = f9bVar.getStoryAvatarParams();
                        rjbVar.c = f9bVar.getImageView().getImageReceiver();
                        rjbVar.g = (View) f9bVar.getParent();
                        rjbVar.k = 1.0f;
                        b(rjbVar);
                        return true;
                    }
                } else if (childAt instanceof wn6) {
                    wn6 wn6Var = (wn6) childAt;
                    if (wn6Var.getStoryItem() != null && wn6Var.getStoryItem().dialogId == j && wn6Var.getStoryItem().messageId == i) {
                        rjbVar.a = wn6Var.getAvatarImageView();
                        rjbVar.m = wn6Var.getStoryAvatarParams();
                        rjbVar.b = wn6Var.getAvatarImageView().getImageReceiver();
                        rjbVar.g = (View) wn6Var.getParent();
                        rjbVar.k = 1.0f;
                        b(rjbVar);
                        return true;
                    }
                } else {
                    continue;
                }
                i4++;
                ojbVar = null;
            }
        }
        return false;
    }

    public udb(cy8 cy8Var) {
        this.c = new int[2];
        this.b = cy8Var;
        this.a = null;
    }
}
