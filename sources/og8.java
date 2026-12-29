// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class og8 extends g9 {
    public boolean c;
    public final /* synthetic */ y73 d;
    public final /* synthetic */ lmb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ rg8 s;
    public final /* synthetic */ boolean[] w;
    public final /* synthetic */ tg8 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public og8(tg8 tg8Var, Context context, y73 y73Var, y73 y73Var2, lmb lmbVar, boolean z, boolean z2, boolean z3, Context context2, rg8 rg8Var, boolean[] zArr) {
        super(context, y73Var, true);
        this.x = tg8Var;
        this.d = y73Var2;
        this.e = lmbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = rg8Var;
        this.w = zArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:262:0x0148, code lost:
    
        if (r1.stories_hidden != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0134, code lost:
    
        if (r8.stories_hidden != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x014a, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:409:0x08fa, code lost:
    
        if (r2.bot_can_edit != false) goto L340;
     */
    /* JADX WARN: Code restructure failed: missing block: B:423:0x0925, code lost:
    
        if (r2.delete_stories != false) goto L340;
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x092f, code lost:
    
        if (r0.delete_stories != false) goto L340;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0983  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0b2e  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0af7  */
    /* JADX WARN: Type inference failed for: r1v139, types: [k2d] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r22v4 */
    @Override // g9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        TL_stories.StoryItem storyItem;
        y73 y73Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        TL_stories.StoryItem storyItem2;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3;
        y73 y73Var2;
        y73 y73Var3;
        String M0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4;
        final og8 og8Var;
        y73 y73Var4;
        String str;
        int i;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5;
        y73 y73Var5;
        ArrayList arrayList;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6;
        byte b;
        wg6 wg6Var;
        r3c r3cVar;
        wg6 wg6Var2;
        String str2;
        String M02;
        int i2;
        String str3;
        int i3;
        ?? r22;
        y73 y73Var6;
        ArrayList arrayList2;
        TLObject tLObject;
        fib fibVar;
        nn[] nnVarArr;
        mdc mdcVar;
        oac n1;
        ArrayList<TLRPC.MessageEntity> arrayList3;
        y73 y73Var7;
        oac n12;
        TL_stories.StoryItem storyItem3;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        bxb O0;
        bxb bxbVar;
        k2d k2dVar;
        byte b2;
        y73 y73Var8;
        y73 y73Var9;
        int i4;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout8;
        String str4;
        int i5;
        bxb bxbVar2;
        long j;
        boolean z;
        k2d k2dVar2;
        boolean z2;
        boolean z3;
        tg8 tg8Var = this.x;
        y73 y73Var10 = tg8Var.f0;
        sg8 sg8Var = tg8Var.s1;
        boolean z4 = this.h;
        Context context = this.r;
        final lmb lmbVar = this.e;
        final y73 y73Var11 = this.d;
        if (z4 || sg8Var.b != null) {
            TL_stories.StoryItem storyItem4 = sg8Var.a;
            if (sg8Var.b != null) {
                storyItem = storyItem4;
                y73Var = y73Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_cancel, fj6.M0(2131752532, null), false, y73Var11).setOnClickListener(new jg8(this, (byte) 0));
            } else {
                storyItem = storyItem4;
                y73Var = y73Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (storyItem == null) {
                return;
            }
            if ((tg8Var.g1 || tg8Var.w1.g(tg8Var.f1)) && !sg8Var.f && (storyItem2 = sg8Var.a) != null) {
                HashSet hashSet = storyItem2.albums != null ? new HashSet(storyItem2.albums) : new HashSet();
                h16 h16Var = new h16(actionBarPopupWindow$ActionBarPopupWindowLayout2, y73Var);
                h16Var.b(R.drawable.ic_ab_back, fj6.M0(2131753710, null), new dy2(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 1), false);
                h16Var.k();
                lfb A = tg8Var.getStoriesController().A(tg8Var.f1, true);
                lfb A2 = tg8Var.w1.A(tg8Var.f1, false);
                boolean z5 = A2 != null && A2.a();
                y73 y73Var12 = y73Var;
                y73Var = y73Var12;
                h16.e(h16Var, A, hashSet, z5, new s28((Object) this, (Object) y73Var, (Object) storyItem2, (byte) 14), new bw0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) y73Var12, (byte) 16));
                int b3 = actionBarPopupWindow$ActionBarPopupWindowLayout2.b(h16Var.I);
                a8 a8Var = new a8(0, y73Var, tg8Var.getContext(), false, false);
                tg8Var.i3 = a8Var;
                a8Var.k(fj6.M0(2131744225, null), R.drawable.menu_album_add, null);
                a8 a8Var2 = tg8Var.i3;
                a8Var2.T = new ig8(actionBarPopupWindow$ActionBarPopupWindowLayout2, b3, (byte) 1);
                a8Var2.setOnClickListener(new jg8(this, (byte) 15));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(tg8Var.i3);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.c = true;
                j8 j8Var = new j8(yle.B8, y73Var, tg8Var.getContext());
                j8Var.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(j8Var, euh.o(-1, 8));
            }
            byte b4 = 13;
            if (tg8Var.g1) {
                boolean isEmpty = storyItem.privacy.isEmpty();
                int i6 = tg8Var.g2;
                vjb vjbVar = isEmpty ? new vjb(3, i6, new ArrayList()) : new vjb(i6, storyItem.privacy);
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                y73Var2 = y73Var;
                a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_view_file, fj6.M0(2131742189, null), false, y73Var2);
                c.setSubtext(vjbVar.toString());
                c.setOnClickListener(new l35(this, vjbVar, storyItem, b4));
                c.setItemHeight(56);
            } else {
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                y73Var2 = y73Var;
            }
            t(actionBarPopupWindow$ActionBarPopupWindowLayout3, false);
            if (tg8Var.g1 || this.f) {
                j8 j8Var2 = new j8(yle.B8, y73Var2, tg8Var.getContext());
                j8Var2.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout3.a(j8Var2, euh.o(-1, 8));
            }
            if (!tg8Var.G2 && !sg8Var.f && ((tg8Var.u0() || mk7.w1(tg8Var.g2).p5()) && this.n)) {
                a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_edit, fj6.M0(tg8Var.u0() ? 2131751211 : 2131751143, null), false, y73Var2);
                tg8Var.W0 = c2;
                y73 y73Var13 = y73Var2;
                y73Var2 = y73Var13;
                c2.setOnClickListener(new yi(this, y73Var13, this.r, lmbVar, this.s, (byte) 12));
                if (tg8Var.w1.L(tg8Var.f1) && sg8Var.e && !apa.b()) {
                    tg8Var.W0.setAlpha(0.5f);
                }
            }
            TL_stories.StoryItem storyItem5 = sg8Var.a;
            if (storyItem5 == null || !sg8Var.e || sg8Var.f || !(storyItem5.pinned || tg8Var.v0())) {
                y73Var3 = y73Var2;
            } else {
                y73Var3 = y73Var2;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_cover_stories, fj6.M0(2131744090, null), false, y73Var2).setOnClickListener(new yi(this, this.r, storyItem, lmbVar, this.s, (byte) 13));
            }
            if ((tg8Var.g1 || (tg8Var.h1 && mk7.w1(tg8Var.g2).S1().g(storyItem.dialogId))) && !sg8Var.f) {
                boolean z6 = storyItem.pinned;
                boolean z7 = !z6;
                if (tg8Var.g1) {
                    if (z6) {
                        str = null;
                        i = 2131754090;
                    } else {
                        i = 2131745438;
                        str = null;
                    }
                    M0 = fj6.M0(i, str);
                } else {
                    M0 = fj6.M0(!z6 ? 2131745439 : 2131745843, null);
                }
                y73 y73Var14 = y73Var3;
                a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !z6 ? R.drawable.msg_save_story : R.drawable.menu_unsave_story, M0, false, y73Var14);
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                f93 f93Var = new f93(this, storyItem, z7, y73Var14, (byte) 5);
                og8Var = this;
                y73Var4 = y73Var14;
                c3.setOnClickListener(f93Var);
            } else {
                og8Var = this;
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                y73Var4 = y73Var3;
            }
            og8Var.u(actionBarPopupWindow$ActionBarPopupWindowLayout4, storyItem);
            if (tg8Var.G2 || sg8Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                y73Var5 = y73Var4;
            } else {
                if (sg8Var.e) {
                    i3 = 2131745437;
                    str3 = null;
                } else {
                    str3 = null;
                    i3 = 2131745468;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                y73Var5 = y73Var4;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_gallery, fj6.M0(i3, str3), false, y73Var5).setOnClickListener(new jg8(og8Var, (byte) 11));
            }
            if (!mk7.w1(tg8Var.g2).R3() && !sg8Var.f && !tg8Var.h1) {
                tg8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout5);
            }
            if (tg8Var.h1 && tg8Var.y2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_link, fj6.M0(2131751685, null), false, y73Var5).setOnClickListener(new jg8(og8Var, (byte) 12));
            }
            if (tg8Var.y2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, fj6.M0(2131752925, null), false, y73Var5).setOnClickListener(new jg8(og8Var, b4));
            }
            TL_stories.StoryItem storyItem6 = sg8Var.a;
            if (storyItem6 != null) {
                TLRPC.MessageMedia messageMedia2 = storyItem6.media;
                if ((messageMedia2 instanceof TLRPC.TL_messageMediaVideoStream) && (wg6Var2 = wg6.Q) != null && wg6Var2.i(((TLRPC.TL_messageMediaVideoStream) messageMedia2).call)) {
                    wg6 wg6Var3 = wg6.Q;
                    boolean z8 = wg6Var3 != null && wg6Var3.r();
                    if (z8) {
                        str2 = null;
                        M02 = fj6.M0(2131743264, null);
                        i2 = R.drawable.msg_voice_unmuted;
                    } else {
                        str2 = null;
                        M02 = fj6.M0(2131747915, null);
                        i2 = R.drawable.msg_voice_muted;
                    }
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i2, M02, false, y73Var5).setOnClickListener(new w6(og8Var, z8, (byte) 6));
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_camera_retake, fj6.M0(2131754747, str2), false, y73Var5).setOnClickListener(new jg8(og8Var, (byte) 14));
                }
            }
            if (sg8Var.f) {
                final byte b5 = 0;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, fj6.M0(2131746753, null), false, y73Var5).setOnClickListener(new View.OnClickListener(og8Var) { // from class: kg8
                    public final /* synthetic */ og8 b;

                    {
                        this.b = og8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b5;
                        lmb lmbVar2 = lmbVar;
                        og8 og8Var2 = this.b;
                        switch (b6) {
                            case 0:
                                og8 og8Var3 = og8Var2.x.X0;
                                if (og8Var3 != null) {
                                    og8Var3.a();
                                }
                                lmbVar2.S();
                                break;
                            default:
                                og8 og8Var4 = og8Var2.x.X0;
                                if (og8Var4 != null) {
                                    og8Var4.a();
                                }
                                lmbVar2.S();
                                break;
                        }
                    }
                });
            }
            if (sg8Var.f && (tg8Var.f1 == t9f.h(tg8Var.g2).e() || qe2.w(14, mk7.w1(tg8Var.g2).O0(Long.valueOf(-tg8Var.f1))) || ((wg6Var = lmbVar.E0) != null && sg8Var.i(wg6Var.j()) && (r3cVar = lmbVar.E0.s) != null && r3cVar.creator))) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_settings_old, fj6.M0(2131748426, null), false, y73Var5).setOnClickListener(new lg8(og8Var, y73Var5, lmbVar, (byte) 0));
            }
            if (sg8Var.f) {
                a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_remove, fj6.M0(2131748456, null), false, y73Var5);
                int i7 = yle.k7;
                c4.i(0.12f, i7);
                c4.d(y73Var5.h(i7), y73Var5.h(i7));
                c4.setOnClickListener(new lg8(og8Var, y73Var5, lmbVar, (byte) 1));
            }
            if (!sg8Var.f) {
                if (!tg8Var.g1) {
                    xfb S1 = mk7.w1(tg8Var.g2).S1();
                    TL_stories.StoryItem storyItem7 = sg8Var.a;
                    int i8 = S1.a;
                    if (storyItem7 != null) {
                        if (storyItem7.dialogId != t9f.h(i8).e()) {
                            if (storyItem7.dialogId > 0) {
                                k2d b22 = mk7.w1(i8).b2(Long.valueOf(storyItem7.dialogId));
                                if (b22 != null) {
                                    if (b22.bot) {
                                    }
                                }
                            }
                            if (storyItem7.dialogId < 0) {
                                bxb O02 = mk7.w1(i8).O0(Long.valueOf(-storyItem7.dialogId));
                                if (O02 != null) {
                                    if (!O02.creator) {
                                        boolean z9 = storyItem7.out;
                                        if (z9) {
                                            TLRPC.TL_chatAdminRights tL_chatAdminRights = O02.admin_rights;
                                            if (tL_chatAdminRights != null) {
                                                if (!tL_chatAdminRights.post_stories) {
                                                }
                                            }
                                        }
                                        if (!z9) {
                                            TLRPC.TL_chatAdminRights tL_chatAdminRights2 = O02.admin_rights;
                                            if (tL_chatAdminRights2 != null) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                arrayList = null;
                actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, R.drawable.msg_delete, fj6.M0(2131751521, null), false, y73Var5);
                int i9 = yle.k7;
                c5.i(0.12f, i9);
                c5.d(y73Var5.h(i9), y73Var5.h(i9));
                b = 1;
                c5.setOnClickListener(new jg8(og8Var, b));
                r22 = (sg8Var != null || (storyItem3 = sg8Var.a) == null || (messageMedia = storyItem3.media) == null || (!dc7.j3(messageMedia.document) && ((photo = sg8Var.a.media.photo) == null || !photo.has_stickers))) ? 0 : b;
                if (sg8Var == null) {
                    HashSet hashSet2 = new HashSet();
                    arrayList2 = new ArrayList();
                    TL_stories.StoryItem storyItem8 = sg8Var.a;
                    if (storyItem8 != null && storyItem8.media_areas != null) {
                        for (int i10 = 0; i10 < sg8Var.a.media_areas.size(); i10++) {
                            mdc mdcVar2 = sg8Var.a.media_areas.get(i10);
                            if (mdcVar2 instanceof wdc) {
                                TLRPC.Reaction reaction = mdcVar2.reaction;
                                if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                                    TLRPC.Document e = cn.e(tg8Var.g2, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
                                    if (e != null && (n12 = dc7.n1(e)) != null && !hashSet2.contains(Long.valueOf(n12.id))) {
                                        hashSet2.add(Long.valueOf(n12.id));
                                        arrayList2.add(n12);
                                    }
                                }
                            }
                        }
                    }
                    TL_stories.StoryItem storyItem9 = sg8Var.a;
                    if (storyItem9 == null || (arrayList3 = storyItem9.entities) == null || arrayList3.isEmpty()) {
                        y73Var6 = y73Var5;
                        wfb wfbVar = sg8Var.b;
                        if (wfbVar != null && (fibVar = wfbVar.c) != null) {
                            if (fibVar.T0 != null) {
                                for (int i11 = 0; i11 < sg8Var.b.c.T0.size(); i11++) {
                                    wdf wdfVar = (wdf) sg8Var.b.c.T0.get(i11);
                                    if (wdfVar.a == 4 && (mdcVar = wdfVar.N) != null) {
                                        TLRPC.Reaction reaction2 = mdcVar.reaction;
                                        if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                            TLRPC.Document e2 = cn.e(tg8Var.g2, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id);
                                            if (e2 != null && (n1 = dc7.n1(e2)) != null && !hashSet2.contains(Long.valueOf(n1.id))) {
                                                hashSet2.add(Long.valueOf(n1.id));
                                                arrayList2.add(n1);
                                            }
                                        }
                                    }
                                }
                            }
                            CharSequence charSequence = sg8Var.b.c.C0;
                            if ((charSequence instanceof Spanned) && (nnVarArr = (nn[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), nn.class)) != null) {
                                for (nn nnVar : nnVarArr) {
                                    TLRPC.Document document = nnVar.document;
                                    if (document == null) {
                                        document = cn.e(tg8Var.g2, nnVar.documentId);
                                    }
                                    if (document != null) {
                                        oac n13 = dc7.n1(document);
                                        if (!hashSet2.contains(Long.valueOf(n13.id))) {
                                            hashSet2.add(Long.valueOf(n13.id));
                                            arrayList2.add(n13);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        int i12 = 0;
                        while (i12 < sg8Var.a.entities.size()) {
                            TLRPC.MessageEntity messageEntity = sg8Var.a.entities.get(i12);
                            if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                TLRPC.Document document2 = tL_messageEntityCustomEmoji.document;
                                if (document2 == null) {
                                    y73Var7 = y73Var5;
                                    document2 = cn.e(tg8Var.g2, tL_messageEntityCustomEmoji.document_id);
                                } else {
                                    y73Var7 = y73Var5;
                                }
                                if (document2 != null) {
                                    oac n14 = dc7.n1(document2);
                                    if (!hashSet2.contains(Long.valueOf(n14.id))) {
                                        hashSet2.add(Long.valueOf(n14.id));
                                        arrayList2.add(n14);
                                    }
                                }
                            } else {
                                y73Var7 = y73Var5;
                            }
                            i12++;
                            y73Var5 = y73Var7;
                        }
                        y73Var6 = y73Var5;
                    }
                } else {
                    y73Var6 = y73Var5;
                    arrayList2 = arrayList;
                }
                boolean z10 = arrayList2 == null && !arrayList2.isEmpty();
                if (r22 == 0 || z10) {
                    y73 y73Var15 = y73Var6;
                    j8 j8Var3 = new j8(yle.B8, y73Var15, context);
                    j8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(j8Var3, euh.o(-1, 8));
                    TLRPC.MessageMedia messageMedia3 = sg8Var.a.media;
                    tLObject = messageMedia3.document;
                    if (tLObject == null) {
                        tLObject = messageMedia3.photo;
                    }
                    xhb xhbVar = new xhb(og8Var.r, tg8Var.g2, tLObject, sg8Var.a, r22, arrayList2, y73Var15);
                    xhbVar.setOnClickListener(new wy5(og8Var, xhbVar, (byte) 22));
                    xhbVar.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(xhbVar, euh.o(-1, -2));
                }
                return;
            }
        } else {
            t(actionBarPopupWindow$ActionBarPopupWindowLayout, true);
            final String p = dz7.p(tg8Var.f1, 0L, false);
            boolean l0 = NotificationsCustomSettingsActivity.l0(tg8Var.g2, tg8Var.f1);
            long j2 = tg8Var.f1;
            int i13 = tg8Var.g2;
            if (j2 > 0) {
                ?? b23 = mk7.w1(i13).b2(Long.valueOf(tg8Var.f1));
                bxbVar = b23;
                O0 = null;
                k2dVar = b23;
            } else {
                O0 = mk7.w1(i13).O0(Long.valueOf(-tg8Var.f1));
                bxbVar = O0;
                k2dVar = null;
            }
            String trim = k2dVar == null ? O0 == null ? "" : O0.title : faf.k(k2dVar, true).trim();
            int indexOf = trim.indexOf(" ");
            if (indexOf > 0) {
                trim = trim.substring(0, indexOf);
            }
            final String str5 = trim;
            if (faf.C(tg8Var.f1) || tg8Var.u0()) {
                b2 = 5;
                y73Var8 = y73Var11;
                og8Var = this;
            } else {
                if (l0) {
                    bxbVar2 = O0;
                    j = 0;
                    a8 c6 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_mute, fj6.M0(2131747395, null), false, y73Var11);
                    final byte b6 = 0;
                    k2dVar2 = k2dVar;
                    z = false;
                    final bxb bxbVar3 = bxbVar;
                    View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: mg8
                        public final /* synthetic */ og8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b7 = b6;
                            String str6 = str5;
                            TLObject tLObject2 = bxbVar3;
                            y73 y73Var16 = y73Var11;
                            String str7 = p;
                            og8 og8Var2 = this.b;
                            switch (b7) {
                                case 0:
                                    tg8 tg8Var2 = og8Var2.x;
                                    mk7.w1(tg8Var2.g2).c4.edit().putBoolean("stories_" + str7, false).apply();
                                    dz7.n(tg8Var2.g2).c0(tg8Var2.f1, 0L, true);
                                    o41 V = new v41(tg8Var2.G0, y73Var16).V(Arrays.asList(tLObject2), nm.X2(fj6.a0("NotificationsStoryMutedHint", null, 2131747394, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    og8 og8Var3 = tg8Var2.X0;
                                    if (og8Var3 != null) {
                                        og8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    tg8 tg8Var3 = og8Var2.x;
                                    mk7.w1(tg8Var3.g2).c4.edit().putBoolean("stories_" + str7, true).apply();
                                    dz7.n(tg8Var3.g2).c0(tg8Var3.f1, 0L, true);
                                    o41 V2 = new v41(tg8Var3.G0, y73Var16).V(Arrays.asList(tLObject2), nm.X2(fj6.a0("NotificationsStoryUnmutedHint", null, 2131747391, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    og8 og8Var4 = tg8Var3.X0;
                                    if (og8Var4 != null) {
                                        og8Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    y73Var8 = y73Var11;
                    c6.setOnClickListener(onClickListener);
                    c6.setMultiline(false);
                } else {
                    bxbVar2 = O0;
                    j = 0;
                    final bxb bxbVar4 = bxbVar;
                    z = false;
                    k2dVar2 = k2dVar;
                    a8 c7 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unmute, fj6.M0(2131747392, null), false, y73Var11);
                    final byte b7 = 1;
                    View.OnClickListener onClickListener2 = new View.OnClickListener(this) { // from class: mg8
                        public final /* synthetic */ og8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b72 = b7;
                            String str6 = str5;
                            TLObject tLObject2 = bxbVar4;
                            y73 y73Var16 = y73Var11;
                            String str7 = p;
                            og8 og8Var2 = this.b;
                            switch (b72) {
                                case 0:
                                    tg8 tg8Var2 = og8Var2.x;
                                    mk7.w1(tg8Var2.g2).c4.edit().putBoolean("stories_" + str7, false).apply();
                                    dz7.n(tg8Var2.g2).c0(tg8Var2.f1, 0L, true);
                                    o41 V = new v41(tg8Var2.G0, y73Var16).V(Arrays.asList(tLObject2), nm.X2(fj6.a0("NotificationsStoryMutedHint", null, 2131747394, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    og8 og8Var3 = tg8Var2.X0;
                                    if (og8Var3 != null) {
                                        og8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    tg8 tg8Var3 = og8Var2.x;
                                    mk7.w1(tg8Var3.g2).c4.edit().putBoolean("stories_" + str7, true).apply();
                                    dz7.n(tg8Var3.g2).c0(tg8Var3.f1, 0L, true);
                                    o41 V2 = new v41(tg8Var3.G0, y73Var16).V(Arrays.asList(tLObject2), nm.X2(fj6.a0("NotificationsStoryUnmutedHint", null, 2131747391, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    og8 og8Var4 = tg8Var3.X0;
                                    if (og8Var4 != null) {
                                        og8Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    y73Var8 = y73Var11;
                    c7.setOnClickListener(onClickListener2);
                    c7.setMultiline(false);
                }
                zz6.e0(tg8Var.g2).Q0(true);
                boolean z11 = (k2dVar2 == null || k2dVar2.contact || !zz6.e0(tg8Var.g2).J(tg8Var.f1)) ? z : true;
                if (tg8Var.f1 > j) {
                    z2 = (k2dVar2 == null || !k2dVar2.contact) ? z : true;
                    if (k2dVar2 != null) {
                    }
                    z3 = z;
                } else {
                    bxb bxbVar5 = bxbVar2;
                    z2 = (bxbVar5 == null || qe2.r0(bxbVar5)) ? z : true;
                    if (bxbVar5 != null) {
                    }
                    z3 = z;
                }
                if (z11) {
                    og8Var = this;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, fj6.M0(2131744168, null), false, y73Var8).setOnClickListener(new jg8(og8Var, (byte) 3));
                } else {
                    og8Var = this;
                    if (z2) {
                        if (z3) {
                            b2 = 5;
                            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unarchive, fj6.M0(2131743329, null), false, y73Var8).setOnClickListener(new jg8(og8Var, b2));
                        } else {
                            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_archive, fj6.M0(2131754106, null), false, y73Var8).setOnClickListener(new jg8(og8Var, (byte) 4));
                        }
                    }
                }
                b2 = 5;
            }
            if (sg8Var.f) {
                y73Var9 = y73Var8;
                final byte b8 = 1;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, fj6.M0(2131746753, null), false, y73Var8).setOnClickListener(new View.OnClickListener(og8Var) { // from class: kg8
                    public final /* synthetic */ og8 b;

                    {
                        this.b = og8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b62 = b8;
                        lmb lmbVar2 = lmbVar;
                        og8 og8Var2 = this.b;
                        switch (b62) {
                            case 0:
                                og8 og8Var3 = og8Var2.x.X0;
                                if (og8Var3 != null) {
                                    og8Var3.a();
                                }
                                lmbVar2.S();
                                break;
                            default:
                                og8 og8Var4 = og8Var2.x.X0;
                                if (og8Var4 != null) {
                                    og8Var4.a();
                                }
                                lmbVar2.S();
                                break;
                        }
                    }
                });
            } else {
                y73Var9 = y73Var8;
            }
            if (mk7.w1(tg8Var.g2).R3() || !sg8Var.e) {
                i4 = R.drawable.msg_gallery_locked2;
            } else {
                boolean z12 = mk7.w1(tg8Var.g2).W3;
                int i14 = 2131743925;
                if (t9f.h(tg8Var.g2).p()) {
                    if (z12) {
                        i5 = R.drawable.menu_quality_sd;
                        i14 = 2131743928;
                    } else {
                        i5 = R.drawable.menu_quality_hd;
                    }
                    String M03 = fj6.M0(i14, null);
                    i4 = R.drawable.msg_gallery_locked2;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, M03, false, y73Var10).setOnClickListener(new w6(tg8Var, z12, b2));
                } else {
                    i4 = R.drawable.msg_gallery_locked2;
                    Drawable drawable = tg8Var.getContext().getDrawable(i4);
                    drawable.setColorFilter(new PorterDuffColorFilter(so2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                    jf8 jf8Var = new jf8(tg8Var.getContext().getDrawable(R.drawable.menu_quality_hd2), drawable, (byte) 1);
                    int M = nm.M(24.0f);
                    int M2 = nm.M(24.0f);
                    jf8Var.e = M;
                    jf8Var.f = M2;
                    int M3 = nm.M(1.0f);
                    int i15 = -nm.M(2.0f);
                    jf8Var.s = M3;
                    jf8Var.w = i15;
                    a8 c8 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_quality_hd, fj6.M0(2131743925, null), false, y73Var10);
                    c8.setOnClickListener(new cf8(tg8Var, (byte) 11));
                    c8.setIcon(jf8Var);
                }
            }
            if (tg8Var.G2 || !tg8Var.w2 || sg8Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                y73Var5 = y73Var9;
            } else {
                if (t9f.h(tg8Var.g2).p()) {
                    y73Var5 = y73Var9;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_gallery, fj6.M0(2131745458, null), false, y73Var5).setOnClickListener(new jg8(og8Var, (byte) 6));
                } else {
                    y73Var5 = y73Var9;
                    if (!mk7.w1(tg8Var.g2).R3()) {
                        Drawable drawable2 = context.getDrawable(i4);
                        drawable2.setColorFilter(new PorterDuffColorFilter(so2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        jf8 jf8Var2 = new jf8(context.getDrawable(R.drawable.msg_gallery_locked1), drawable2, (byte) 2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        a8 c9 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_gallery, fj6.M0(2131745458, null), false, y73Var5);
                        c9.setIcon(jf8Var2);
                        c9.setOnClickListener(new l35(og8Var, c9, lmbVar, (byte) 14));
                    }
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (!mk7.w1(tg8Var.g2).R3() && !tg8Var.h1) {
                tg8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout7);
            }
            if (tg8Var.y2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_link2, fj6.M0(2131751685, null), false, y73Var5).setOnClickListener(new jg8(og8Var, (byte) 7));
            }
            if (tg8Var.y2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, fj6.M0(2131752925, null), false, y73Var5).setOnClickListener(new jg8(og8Var, (byte) 8));
            }
            TL_stories.StoryItem storyItem10 = sg8Var.a;
            if (storyItem10 != null) {
                if (storyItem10.translated && TextUtils.equals(storyItem10.translatedLng, h2f.E0())) {
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_translate, fj6.M0(2131748946, null), false, y73Var5).setOnClickListener(new jg8(og8Var, (byte) 9));
                } else {
                    x3f x3fVar = mk7.w1(tg8Var.g2).o4;
                    TL_stories.StoryItem storyItem11 = sg8Var.a;
                    x3fVar.getClass();
                    if (storyItem11 != null && !TextUtils.isEmpty(storyItem11.caption) && !oz3.d(storyItem11.caption) && ((storyItem11.detectedLng == null && storyItem11.translatedText != null && TextUtils.equals(storyItem11.translatedLng, h2f.E0())) || ((str4 = storyItem11.detectedLng) != null && !x3fVar.A(str4)))) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_translate, fj6.M0(2131743371, null), false, y73Var5).setOnClickListener(new jg8(og8Var, (byte) 10));
                        og8Var.u(actionBarPopupWindow$ActionBarPopupWindowLayout8, sg8Var.a);
                        if (!tg8Var.G2 && !faf.C(tg8Var.f1) && !tg8Var.u0()) {
                            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, fj6.M0(2131745759, null), false, y73Var5).setOnClickListener(new lg8(og8Var, lmbVar, y73Var5));
                        }
                    }
                }
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            og8Var.u(actionBarPopupWindow$ActionBarPopupWindowLayout8, sg8Var.a);
            if (!tg8Var.G2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, fj6.M0(2131745759, null), false, y73Var5).setOnClickListener(new lg8(og8Var, lmbVar, y73Var5));
            }
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        b = 1;
        arrayList = null;
        if (sg8Var != null) {
        }
        if (sg8Var == null) {
        }
        if (arrayList2 == null) {
        }
        if (r22 == 0) {
        }
        y73 y73Var152 = y73Var6;
        j8 j8Var32 = new j8(yle.B8, y73Var152, context);
        j8Var32.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(j8Var32, euh.o(-1, 8));
        TLRPC.MessageMedia messageMedia32 = sg8Var.a.media;
        tLObject = messageMedia32.document;
        if (tLObject == null) {
        }
        xhb xhbVar2 = new xhb(og8Var.r, tg8Var.g2, tLObject, sg8Var.a, r22, arrayList2, y73Var152);
        xhbVar2.setOnClickListener(new wy5(og8Var, xhbVar2, (byte) 22));
        xhbVar2.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(xhbVar2, euh.o(-1, -2));
    }

    @Override // g9
    public final void l() {
        if (!this.c && !this.w[0]) {
            nm.h3(new fg8(this, (byte) 3));
        }
        tg8 tg8Var = this.x;
        tg8Var.X0 = null;
        tg8Var.W0 = null;
    }

    public final void t(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        sg8 sg8Var;
        boolean z2 = this.f;
        tg8 tg8Var = this.x;
        if (!z2 || ((sg8Var = tg8Var.s1) != null && sg8Var.b != null)) {
            tg8Var.g3 = null;
            tg8Var.h3 = null;
            return;
        }
        Context context = tg8Var.getContext();
        lt8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
        final byte b = 0;
        final ey3 ey3Var = new ey3(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 24);
        d57 d57Var = new d57((byte) 28);
        a8[] a8VarArr = new a8[5];
        d57Var.d = a8VarArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
        d57Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, fj6.M0(2131753710, null), false, null);
        c.setOnClickListener(new z80(swipeBack, (byte) 3));
        c.d(-328966, -328966);
        c.setSelectorColor(268435455);
        View a6Var = new a6(context, (byte) 10);
        a6Var.setMinimumWidth(nm.M(196.0f));
        a6Var.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(a6Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) a6Var.getLayoutParams();
        if (fj6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = nm.M(8.0f);
        a6Var.setLayoutParams(layoutParams);
        v7 v7Var = new v7(context, null);
        d57Var.c = v7Var;
        v7Var.setMinimumWidth(nm.M(196.0f));
        v7Var.setDrawShadow(false);
        v7Var.setBackgroundColor(-14540254);
        v7Var.setTextColor(-1);
        v7Var.setOnValueChange(new ga2(ey3Var, (byte) 6));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(v7Var, euh.o(-1, 44));
        View a6Var2 = new a6(context, (byte) 11);
        a6Var2.setMinimumWidth(nm.M(196.0f));
        a6Var2.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(a6Var2);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) a6Var2.getLayoutParams();
        if (fj6.a0) {
            layoutParams2.gravity = 5;
        }
        layoutParams2.width = -1;
        layoutParams2.height = nm.M(8.0f);
        a6Var2.setLayoutParams(layoutParams2);
        final byte b2 = 3;
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_0_2, fj6.M0(2131744683, null), false, null);
        c2.d(-328966, -328966);
        c2.setOnClickListener(new View.OnClickListener() { // from class: aj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                ey3 ey3Var2 = ey3Var;
                switch (b3) {
                    case 0:
                        ey3Var2.y(true, true, 0.2f);
                        break;
                    case 1:
                        ey3Var2.y(true, true, 0.5f);
                        break;
                    case 2:
                        ey3Var2.y(true, true, 1.0f);
                        break;
                    case 3:
                        ey3Var2.y(true, true, 1.5f);
                        break;
                    default:
                        ey3Var2.y(true, true, 2.0f);
                        break;
                }
            }
        });
        c2.setSelectorColor(268435455);
        a8VarArr[0] = c2;
        a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_slow, fj6.M0(2131744686, null), false, null);
        c3.d(-328966, -328966);
        final byte b3 = 1;
        c3.setOnClickListener(new View.OnClickListener() { // from class: aj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                ey3 ey3Var2 = ey3Var;
                switch (b32) {
                    case 0:
                        ey3Var2.y(true, true, 0.2f);
                        break;
                    case 1:
                        ey3Var2.y(true, true, 0.5f);
                        break;
                    case 2:
                        ey3Var2.y(true, true, 1.0f);
                        break;
                    case 3:
                        ey3Var2.y(true, true, 1.5f);
                        break;
                    default:
                        ey3Var2.y(true, true, 2.0f);
                        break;
                }
            }
        });
        c3.setSelectorColor(268435455);
        a8VarArr[1] = c3;
        a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_normal, fj6.M0(2131744687, null), false, null);
        c4.d(-328966, -328966);
        final byte b4 = 2;
        c4.setOnClickListener(new View.OnClickListener() { // from class: aj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                ey3 ey3Var2 = ey3Var;
                switch (b32) {
                    case 0:
                        ey3Var2.y(true, true, 0.2f);
                        break;
                    case 1:
                        ey3Var2.y(true, true, 0.5f);
                        break;
                    case 2:
                        ey3Var2.y(true, true, 1.0f);
                        break;
                    case 3:
                        ey3Var2.y(true, true, 1.5f);
                        break;
                    default:
                        ey3Var2.y(true, true, 2.0f);
                        break;
                }
            }
        });
        c4.setSelectorColor(268435455);
        a8VarArr[2] = c4;
        a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_fast, fj6.M0(2131744690, null), false, null);
        c5.d(-328966, -328966);
        c5.setOnClickListener(new View.OnClickListener() { // from class: aj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                ey3 ey3Var2 = ey3Var;
                switch (b32) {
                    case 0:
                        ey3Var2.y(true, true, 0.2f);
                        break;
                    case 1:
                        ey3Var2.y(true, true, 0.5f);
                        break;
                    case 2:
                        ey3Var2.y(true, true, 1.0f);
                        break;
                    case 3:
                        ey3Var2.y(true, true, 1.5f);
                        break;
                    default:
                        ey3Var2.y(true, true, 2.0f);
                        break;
                }
            }
        });
        c5.setSelectorColor(268435455);
        a8VarArr[3] = c5;
        a8 c6 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_superfast, fj6.M0(2131744684, null), false, null);
        c6.d(-328966, -328966);
        final byte b5 = 4;
        c6.setOnClickListener(new View.OnClickListener() { // from class: aj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                ey3 ey3Var2 = ey3Var;
                switch (b32) {
                    case 0:
                        ey3Var2.y(true, true, 0.2f);
                        break;
                    case 1:
                        ey3Var2.y(true, true, 0.5f);
                        break;
                    case 2:
                        ey3Var2.y(true, true, 1.0f);
                        break;
                    case 3:
                        ey3Var2.y(true, true, 1.5f);
                        break;
                    default:
                        ey3Var2.y(true, true, 2.0f);
                        break;
                }
            }
        });
        c6.setSelectorColor(268435455);
        a8VarArr[4] = c6;
        tg8Var.g3 = d57Var;
        d57Var.u0(true, lmb.E1);
        Context context2 = tg8Var.getContext();
        y73 y73Var = this.d;
        a8 a8Var = new a8(0, y73Var, context2, false, false);
        tg8Var.h3 = a8Var;
        a8Var.k(fj6.M0(2131744691, null), R.drawable.msg_speed, null);
        tg8Var.a1(true);
        tg8Var.h3.setMinimumWidth(nm.M(196.0f));
        tg8Var.h3.setRightIcon(R.drawable.msg_arrowright);
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(tg8Var.h3);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) tg8Var.h3.getLayoutParams();
        if (fj6.a0) {
            layoutParams3.gravity = 5;
        }
        layoutParams3.width = -1;
        layoutParams3.height = nm.M(48.0f);
        tg8Var.h3.setLayoutParams(layoutParams3);
        int b6 = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) tg8Var.g3.b);
        a8 a8Var2 = tg8Var.h3;
        a8Var2.T = new ig8(actionBarPopupWindow$ActionBarPopupWindowLayout, b6, (byte) 0);
        a8Var2.setOnClickListener(new jg8(this, (byte) 2));
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        if (z) {
            j8 j8Var = new j8(yle.B8, y73Var, tg8Var.getContext());
            j8Var.setTag(R.id.fit_width_tag, 1);
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, euh.o(-1, 8));
        }
    }

    public final void u(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        bxb O0;
        tg8 tg8Var = this.x;
        if (!tg8Var.h1 || storyItem == null || (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) || (O0 = mk7.w1(tg8Var.g2).O0(Long.valueOf(-tg8Var.f1))) == null) {
            return;
        }
        dxb P0 = mk7.w1(tg8Var.g2).P0(O0.id);
        if (P0 == null) {
            P0 = cn7.c0(tg8Var.g2).J0(O0.id, true, new CountDownLatch(1), false, false, 0);
        }
        if (P0 == null || !P0.can_view_stats) {
            return;
        }
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stats, fj6.M0(2131742953, null), false, this.d).setOnClickListener(new th((Object) this, (Object) storyItem, (Object) this.e, (Object) O0, (byte) 14));
    }
}
