// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class r4b implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject h;
    public final /* synthetic */ TLObject n;
    public final /* synthetic */ Object r;

    public /* synthetic */ r4b(o5b o5bVar, boolean[] zArr, TL_stars.StarGift starGift, boolean z, boolean z2, long j, TLRPC.TL_textWithEntities tL_textWithEntities, sca scaVar) {
        this.e = o5bVar;
        this.f = zArr;
        this.h = starGift;
        this.b = z;
        this.d = z2;
        this.c = j;
        this.n = tL_textWithEntities;
        this.r = scaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        TL_stories.StoryItem storyItem;
        h4c h4cVar;
        byte b = this.a;
        Object obj = this.r;
        TLObject tLObject = this.n;
        TLObject tLObject2 = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        int i3 = 0;
        switch (b) {
            case 0:
                ((boolean[]) obj2)[0] = true;
                ((o5b) obj3).g((TL_stars.StarGift) tLObject2, this.b, this.d, this.c, (TLRPC.TL_textWithEntities) tLObject, (sca) obj);
                break;
            default:
                xjb xjbVar = (xjb) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                yae yaeVar = (yae) tLObject2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) tLObject;
                ghb ghbVar = (ghb) obj;
                x73 x73Var = xjbVar.a;
                int i4 = xjbVar.c;
                if (!(tLObject3 instanceof ezc)) {
                    if (tL_error != null) {
                        if (!tL_error.text.startsWith("STORY_LIVE_ALREADY_")) {
                            cib cibVar = xjbVar.u0;
                            if (cibVar != null) {
                                new u41(cibVar.c, x73Var).g0(tL_error, true);
                                ghbVar.run();
                                break;
                            }
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, x73Var, xjbVar.b);
                            String M0 = ki6.M0(2131748465, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            zeVar.X = ki6.M0(2131748466, null);
                            h50.v(null, 2131747396, alertDialog$Builder, null);
                            break;
                        }
                    }
                } else {
                    ezc ezcVar = (ezc) tLObject3;
                    gj7.w1(i4).f4(ezcVar, false);
                    cjb cjbVar = xjbVar.F0;
                    if (cjbVar != null) {
                        cjbVar.destroy(true, null);
                    }
                    ArrayList z0 = gj7.z0(ezcVar, myc.class);
                    int size = z0.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size) {
                            Object obj4 = z0.get(i5);
                            i5++;
                            myc mycVar = (myc) obj4;
                            i = i3;
                            if (mycVar.random_id == yaeVar.random_id) {
                                i2 = mycVar.id;
                            } else {
                                i3 = i;
                            }
                        } else {
                            i = i3;
                            i2 = -1;
                        }
                    }
                    ArrayList z02 = gj7.z0(ezcVar, lyc.class);
                    int size2 = z02.size();
                    int i6 = i;
                    while (i6 < size2) {
                        Object obj5 = z02.get(i6);
                        i6++;
                        TL_stories.StoryItem storyItem2 = ((lyc) obj5).story;
                        if (storyItem2 != null && (storyItem2.id == i2 || i2 == -1)) {
                            storyItem = storyItem2;
                            if (storyItem != null) {
                                TLRPC.MessageMedia messageMedia = storyItem.media;
                                if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                                    h4cVar = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                                    if (h4cVar != null) {
                                        sg6 sg6Var = sg6.Q;
                                        if (sg6Var != null) {
                                            sg6Var.h();
                                            if (sg6.Q != null) {
                                                sg6.Q = null;
                                                yv7 f = yv7.f(i4);
                                                Object[] objArr = new Object[1];
                                                objArr[i] = Long.valueOf(sg6.Q.j());
                                                f.k(yv7.H2, objArr);
                                            }
                                        }
                                        nm.i3(new vk3(xjbVar, this.b, storyItem, this.c, h4cVar, this.d), 100L);
                                        break;
                                    }
                                }
                            }
                            h4cVar = null;
                            if (h4cVar != null) {
                            }
                        }
                    }
                    storyItem = null;
                    if (storyItem != null) {
                    }
                    h4cVar = null;
                    if (h4cVar != null) {
                    }
                }
                break;
        }
    }

    public /* synthetic */ r4b(xjb xjbVar, TLObject tLObject, yae yaeVar, boolean z, long j, boolean z2, TLRPC.TL_error tL_error, ghb ghbVar) {
        this.e = xjbVar;
        this.f = tLObject;
        this.h = yaeVar;
        this.b = z;
        this.c = j;
        this.d = z2;
        this.n = tL_error;
        this.r = ghbVar;
    }
}
