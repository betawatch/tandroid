// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ceb implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject h;
    public final /* synthetic */ TLObject n;
    public final /* synthetic */ Object r;

    public /* synthetic */ ceb(afb afbVar, boolean[] zArr, TL_stars.StarGift starGift, boolean z, boolean z2, long j, TLRPC.TL_textWithEntities tL_textWithEntities, lla llaVar) {
        this.e = afbVar;
        this.f = zArr;
        this.h = starGift;
        this.b = z;
        this.d = z2;
        this.c = j;
        this.n = tL_textWithEntities;
        this.r = llaVar;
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
        TLRPC.InputGroupCall inputGroupCall;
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
                ((afb) obj3).g((TL_stars.StarGift) tLObject2, this.b, this.d, this.c, (TLRPC.TL_textWithEntities) tLObject, (lla) obj);
                break;
            default:
                qtb qtbVar = (qtb) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                TL_stories.TL_startLive tL_startLive = (TL_stories.TL_startLive) tLObject2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) tLObject;
                ibb ibbVar = (ibb) obj;
                y93 y93Var = qtbVar.a;
                int i4 = qtbVar.c;
                if (!(tLObject3 instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!tL_error.text.startsWith("STORY_LIVE_ALREADY_")) {
                            urb urbVar = qtbVar.u0;
                            if (urbVar != null) {
                                new d51(urbVar.c, y93Var).g0(tL_error, true);
                                ibbVar.run();
                                break;
                            }
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, y93Var, qtbVar.b);
                            String M0 = on6.M0(2131748508, null);
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.V = M0;
                            eeVar.X = on6.M0(2131748509, null);
                            y40.v(null, 2131747437, alertDialog$Builder, null);
                            break;
                        }
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject3;
                    ep7.s1(i4).Z3(updates, false);
                    wsb wsbVar = qtbVar.F0;
                    if (wsbVar != null) {
                        wsbVar.destroy(true, null);
                    }
                    ArrayList y0 = ep7.y0(updates, TL_update.TL_updateStoryID.class);
                    int size = y0.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size) {
                            Object obj4 = y0.get(i5);
                            i5++;
                            TL_update.TL_updateStoryID tL_updateStoryID = (TL_update.TL_updateStoryID) obj4;
                            i = i3;
                            if (tL_updateStoryID.random_id == tL_startLive.random_id) {
                                i2 = tL_updateStoryID.id;
                            } else {
                                i3 = i;
                            }
                        } else {
                            i = i3;
                            i2 = -1;
                        }
                    }
                    ArrayList y02 = ep7.y0(updates, TL_stories.TL_updateStory.class);
                    int size2 = y02.size();
                    int i6 = i;
                    while (i6 < size2) {
                        Object obj5 = y02.get(i6);
                        i6++;
                        TL_stories.StoryItem storyItem2 = ((TL_stories.TL_updateStory) obj5).story;
                        if (storyItem2 != null && (storyItem2.id == i2 || i2 == -1)) {
                            storyItem = storyItem2;
                            if (storyItem != null) {
                                TLRPC.MessageMedia messageMedia = storyItem.media;
                                if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                                    inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                                    if (inputGroupCall != null) {
                                        wl6 wl6Var = wl6.Q;
                                        if (wl6Var != null) {
                                            wl6Var.h();
                                            if (wl6.Q != null) {
                                                wl6.Q = null;
                                                v18 f = v18.f(i4);
                                                Object[] objArr = new Object[1];
                                                objArr[i] = Long.valueOf(wl6.Q.j());
                                                f.k(v18.H2, objArr);
                                            }
                                        }
                                        cm.g3(new vm3(qtbVar, this.b, storyItem, this.c, inputGroupCall, this.d), 100L);
                                        break;
                                    }
                                }
                            }
                            inputGroupCall = null;
                            if (inputGroupCall != null) {
                            }
                        }
                    }
                    storyItem = null;
                    if (storyItem != null) {
                    }
                    inputGroupCall = null;
                    if (inputGroupCall != null) {
                    }
                }
                break;
        }
    }

    public /* synthetic */ ceb(qtb qtbVar, TLObject tLObject, TL_stories.TL_startLive tL_startLive, boolean z, long j, boolean z2, TLRPC.TL_error tL_error, ibb ibbVar) {
        this.e = qtbVar;
        this.f = tLObject;
        this.h = tL_startLive;
        this.b = z;
        this.c = j;
        this.d = z2;
        this.n = tL_error;
        this.r = ibbVar;
    }
}
