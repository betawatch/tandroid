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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class em8 extends i9 {
    public boolean c;
    public final /* synthetic */ ab3 d;
    public final /* synthetic */ nvb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ hm8 s;
    public final /* synthetic */ boolean[] w;
    public final /* synthetic */ jm8 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public em8(jm8 jm8Var, Context context, ab3 ab3Var, ab3 ab3Var2, nvb nvbVar, boolean z, boolean z2, boolean z3, Context context2, hm8 hm8Var, boolean[] zArr) {
        super(context, ab3Var, true);
        this.x = jm8Var;
        this.d = ab3Var2;
        this.e = nvbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = hm8Var;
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
    /* JADX WARN: Code restructure failed: missing block: B:410:0x0903, code lost:
    
        if (r2.bot_can_edit != false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x092e, code lost:
    
        if (r2.delete_stories != false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:429:0x0938, code lost:
    
        if (r0.delete_stories != false) goto L341;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x098c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0b37  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0b00  */
    /* JADX WARN: Type inference failed for: r1v140, types: [org.telegram.tgnet.TLRPC$User] */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r21v4 */
    @Override // i9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        TL_stories.StoryItem storyItem;
        ab3 ab3Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        TL_stories.StoryItem storyItem2;
        TL_stories.StoryItem storyItem3;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3;
        TL_stories.StoryItem storyItem4;
        ab3 ab3Var2;
        ab3 ab3Var3;
        String M0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4;
        final em8 em8Var;
        ab3 ab3Var4;
        String str;
        int i;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5;
        ab3 ab3Var5;
        ArrayList arrayList;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6;
        byte b;
        cn6 cn6Var;
        TLRPC.GroupCall groupCall;
        cn6 cn6Var2;
        String str2;
        String M02;
        int i2;
        String str3;
        int i3;
        ?? r21;
        ab3 ab3Var6;
        ArrayList arrayList2;
        TLObject tLObject;
        crb crbVar;
        co[] coVarArr;
        TL_stories.MediaArea mediaArea;
        TLRPC.InputStickerSet m1;
        ArrayList<TLRPC.MessageEntity> arrayList3;
        ab3 ab3Var7;
        TLRPC.InputStickerSet m12;
        TL_stories.StoryItem storyItem5;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        TLRPC.Chat O0;
        TLRPC.Chat chat;
        TLRPC.User user;
        byte b2;
        ab3 ab3Var8;
        ab3 ab3Var9;
        int i4;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout8;
        String str4;
        int i5;
        TLRPC.Chat chat2;
        long j;
        boolean z;
        TLRPC.User user2;
        boolean z2;
        boolean z3;
        jm8 jm8Var = this.x;
        ab3 ab3Var10 = jm8Var.f0;
        im8 im8Var = jm8Var.s1;
        boolean z4 = this.h;
        Context context = this.r;
        final nvb nvbVar = this.e;
        final ab3 ab3Var11 = this.d;
        if (z4 || im8Var.b != null) {
            TL_stories.StoryItem storyItem6 = im8Var.a;
            if (im8Var.b != null) {
                storyItem = storyItem6;
                ab3Var = ab3Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_cancel, uo6.M0(2131752532, null), false, ab3Var11).setOnClickListener(new zl8(this, (byte) 0));
            } else {
                storyItem = storyItem6;
                ab3Var = ab3Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (storyItem == null) {
                return;
            }
            if (!(jm8Var.g1 || jm8Var.w1.g(jm8Var.f1)) || im8Var.f || (storyItem2 = im8Var.a) == null) {
                storyItem3 = storyItem;
            } else {
                HashSet hashSet = storyItem2.albums != null ? new HashSet(storyItem2.albums) : new HashSet();
                d76 d76Var = new d76(actionBarPopupWindow$ActionBarPopupWindowLayout2, ab3Var);
                d76Var.b(R.drawable.ic_ab_back, uo6.M0(2131753710, null), new b13(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 1), false);
                d76Var.k();
                storyItem3 = storyItem;
                job A = jm8Var.getStoriesController().A(jm8Var.f1, true);
                job A2 = jm8Var.w1.A(jm8Var.f1, false);
                boolean z5 = A2 != null && A2.a();
                m98 m98Var = new m98((Object) this, (Object) ab3Var, (Object) storyItem2, (byte) 11);
                ab3 ab3Var12 = ab3Var;
                ab3Var = ab3Var12;
                d76.e(d76Var, A, hashSet, z5, m98Var, new fx0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) ab3Var12, (byte) 16));
                int b3 = actionBarPopupWindow$ActionBarPopupWindowLayout2.b(d76Var.I);
                c8 c8Var = new c8(0, ab3Var, jm8Var.getContext(), false, false);
                jm8Var.i3 = c8Var;
                c8Var.k(uo6.M0(2131744258, null), R.drawable.menu_album_add, null);
                c8 c8Var2 = jm8Var.i3;
                c8Var2.T = new yl8(actionBarPopupWindow$ActionBarPopupWindowLayout2, b3, (byte) 1);
                c8Var2.setOnClickListener(new zl8(this, (byte) 15));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(jm8Var.i3);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.c = true;
                l8 l8Var = new l8(d7c.B8, ab3Var, jm8Var.getContext());
                l8Var.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(l8Var, eff.o(-1, 8));
            }
            byte b4 = 13;
            if (jm8Var.g1) {
                storyItem4 = storyItem3;
                boolean isEmpty = storyItem4.privacy.isEmpty();
                int i6 = jm8Var.g2;
                wsb wsbVar = isEmpty ? new wsb(3, i6, new ArrayList()) : new wsb(i6, storyItem4.privacy);
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                ab3Var2 = ab3Var;
                c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_view_file, uo6.M0(2131742224, null), false, ab3Var2);
                c.setSubtext(wsbVar.toString());
                c.setOnClickListener(new o75(this, wsbVar, storyItem4, b4));
                c.setItemHeight(56);
            } else {
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                storyItem4 = storyItem3;
                ab3Var2 = ab3Var;
            }
            s(actionBarPopupWindow$ActionBarPopupWindowLayout3, false);
            if (jm8Var.g1 || this.f) {
                l8 l8Var2 = new l8(d7c.B8, ab3Var2, jm8Var.getContext());
                l8Var2.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout3.a(l8Var2, eff.o(-1, 8));
            }
            if (!jm8Var.G2 && !im8Var.f && ((jm8Var.u0() || cq7.w1(jm8Var.g2).q5()) && this.n)) {
                c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_edit, uo6.M0(jm8Var.u0() ? 2131751211 : 2131751143, null), false, ab3Var2);
                jm8Var.W0 = c2;
                ab3 ab3Var13 = ab3Var2;
                ab3Var2 = ab3Var13;
                c2.setOnClickListener(new ij(this, ab3Var13, this.r, nvbVar, this.s, (byte) 12));
                if (jm8Var.w1.L(jm8Var.f1) && im8Var.e && !xwa.b()) {
                    jm8Var.W0.setAlpha(0.5f);
                }
            }
            TL_stories.StoryItem storyItem7 = im8Var.a;
            if (storyItem7 == null || !im8Var.e || im8Var.f || !(storyItem7.pinned || jm8Var.v0())) {
                ab3Var3 = ab3Var2;
            } else {
                ab3Var3 = ab3Var2;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_cover_stories, uo6.M0(2131744124, null), false, ab3Var2).setOnClickListener(new ij(this, this.r, storyItem4, nvbVar, this.s, (byte) 13));
            }
            if ((jm8Var.g1 || (jm8Var.h1 && cq7.w1(jm8Var.g2).S1().g(storyItem4.dialogId))) && !im8Var.f) {
                boolean z6 = storyItem4.pinned;
                boolean z7 = !z6;
                if (jm8Var.g1) {
                    if (z6) {
                        str = null;
                        i = 2131754090;
                    } else {
                        i = 2131745471;
                        str = null;
                    }
                    M0 = uo6.M0(i, str);
                } else {
                    M0 = uo6.M0(!z6 ? 2131745472 : 2131745876, null);
                }
                ab3 ab3Var14 = ab3Var3;
                c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !z6 ? R.drawable.msg_save_story : R.drawable.menu_unsave_story, M0, false, ab3Var14);
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                hc3 hc3Var = new hc3(this, storyItem4, z7, ab3Var14, (byte) 5);
                em8Var = this;
                ab3Var4 = ab3Var14;
                c3.setOnClickListener(hc3Var);
            } else {
                em8Var = this;
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                ab3Var4 = ab3Var3;
            }
            em8Var.t(actionBarPopupWindow$ActionBarPopupWindowLayout4, storyItem4);
            if (jm8Var.G2 || im8Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                ab3Var5 = ab3Var4;
            } else {
                if (im8Var.e) {
                    i3 = 2131745470;
                    str3 = null;
                } else {
                    str3 = null;
                    i3 = 2131745501;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                ab3Var5 = ab3Var4;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_gallery, uo6.M0(i3, str3), false, ab3Var5).setOnClickListener(new zl8(em8Var, (byte) 11));
            }
            if (!cq7.w1(jm8Var.g2).S3() && !im8Var.f && !jm8Var.h1) {
                jm8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout5);
            }
            if (jm8Var.h1 && jm8Var.y2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_link, uo6.M0(2131751685, null), false, ab3Var5).setOnClickListener(new zl8(em8Var, (byte) 12));
            }
            if (jm8Var.y2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, uo6.M0(2131752925, null), false, ab3Var5).setOnClickListener(new zl8(em8Var, b4));
            }
            TL_stories.StoryItem storyItem8 = im8Var.a;
            if (storyItem8 != null) {
                TLRPC.MessageMedia messageMedia2 = storyItem8.media;
                if ((messageMedia2 instanceof TLRPC.TL_messageMediaVideoStream) && (cn6Var2 = cn6.Q) != null && cn6Var2.i(((TLRPC.TL_messageMediaVideoStream) messageMedia2).call)) {
                    cn6 cn6Var3 = cn6.Q;
                    boolean z8 = cn6Var3 != null && cn6Var3.r();
                    if (z8) {
                        str2 = null;
                        M02 = uo6.M0(2131743298, null);
                        i2 = R.drawable.msg_voice_unmuted;
                    } else {
                        str2 = null;
                        M02 = uo6.M0(2131747948, null);
                        i2 = R.drawable.msg_voice_muted;
                    }
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i2, M02, false, ab3Var5).setOnClickListener(new x6((byte) 6, em8Var, z8));
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_camera_retake, uo6.M0(2131754747, str2), false, ab3Var5).setOnClickListener(new zl8(em8Var, (byte) 14));
                }
            }
            if (im8Var.f) {
                final byte b5 = 0;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, uo6.M0(2131746786, null), false, ab3Var5).setOnClickListener(new View.OnClickListener(em8Var) { // from class: am8
                    public final /* synthetic */ em8 b;

                    {
                        this.b = em8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b5;
                        nvb nvbVar2 = nvbVar;
                        em8 em8Var2 = this.b;
                        switch (b6) {
                            case 0:
                                em8 em8Var3 = em8Var2.x.X0;
                                if (em8Var3 != null) {
                                    em8Var3.a();
                                }
                                nvbVar2.S();
                                break;
                            default:
                                em8 em8Var4 = em8Var2.x.X0;
                                if (em8Var4 != null) {
                                    em8Var4.a();
                                }
                                nvbVar2.S();
                                break;
                        }
                    }
                });
            }
            if (im8Var.f && (jm8Var.f1 == yuc.h(jm8Var.g2).e() || fh2.w(14, cq7.w1(jm8Var.g2).O0(Long.valueOf(-jm8Var.f1))) || ((cn6Var = nvbVar.E0) != null && im8Var.i(cn6Var.j()) && (groupCall = nvbVar.E0.s) != null && groupCall.creator))) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_settings_old, uo6.M0(2131748429, null), false, ab3Var5).setOnClickListener(new bm8(em8Var, ab3Var5, nvbVar, (byte) 0));
            }
            if (im8Var.f) {
                c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_remove, uo6.M0(2131748459, null), false, ab3Var5);
                int i7 = d7c.k7;
                c4.i(0.12f, i7);
                c4.d(ab3Var5.h(i7), ab3Var5.h(i7));
                c4.setOnClickListener(new bm8(em8Var, ab3Var5, nvbVar, (byte) 1));
            }
            if (!im8Var.f) {
                if (!jm8Var.g1) {
                    uob S1 = cq7.w1(jm8Var.g2).S1();
                    TL_stories.StoryItem storyItem9 = im8Var.a;
                    int i8 = S1.a;
                    if (storyItem9 != null) {
                        if (storyItem9.dialogId != yuc.h(i8).e()) {
                            if (storyItem9.dialogId > 0) {
                                TLRPC.User b22 = cq7.w1(i8).b2(Long.valueOf(storyItem9.dialogId));
                                if (b22 != null) {
                                    if (b22.bot) {
                                    }
                                }
                            }
                            if (storyItem9.dialogId < 0) {
                                TLRPC.Chat O02 = cq7.w1(i8).O0(Long.valueOf(-storyItem9.dialogId));
                                if (O02 != null) {
                                    if (!O02.creator) {
                                        boolean z9 = storyItem9.out;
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
                c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, R.drawable.msg_delete, uo6.M0(2131751521, null), false, ab3Var5);
                int i9 = d7c.k7;
                c5.i(0.12f, i9);
                c5.d(ab3Var5.h(i9), ab3Var5.h(i9));
                b = 1;
                c5.setOnClickListener(new zl8(em8Var, b));
                r21 = (im8Var != null || (storyItem5 = im8Var.a) == null || (messageMedia = storyItem5.media) == null || (!qh7.h3(messageMedia.document) && ((photo = im8Var.a.media.photo) == null || !photo.has_stickers))) ? 0 : b;
                if (im8Var == null) {
                    HashSet hashSet2 = new HashSet();
                    arrayList2 = new ArrayList();
                    TL_stories.StoryItem storyItem10 = im8Var.a;
                    if (storyItem10 != null && storyItem10.media_areas != null) {
                        for (int i10 = 0; i10 < im8Var.a.media_areas.size(); i10++) {
                            TL_stories.MediaArea mediaArea2 = im8Var.a.media_areas.get(i10);
                            if (mediaArea2 instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                                TLRPC.Reaction reaction = mediaArea2.reaction;
                                if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                                    TLRPC.Document e = rn.e(jm8Var.g2, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
                                    if (e != null && (m12 = qh7.m1(e)) != null && !hashSet2.contains(Long.valueOf(m12.id))) {
                                        hashSet2.add(Long.valueOf(m12.id));
                                        arrayList2.add(m12);
                                    }
                                }
                            }
                        }
                    }
                    TL_stories.StoryItem storyItem11 = im8Var.a;
                    if (storyItem11 == null || (arrayList3 = storyItem11.entities) == null || arrayList3.isEmpty()) {
                        ab3Var6 = ab3Var5;
                        tob tobVar = im8Var.b;
                        if (tobVar != null && (crbVar = tobVar.c) != null) {
                            if (crbVar.T0 != null) {
                                for (int i11 = 0; i11 < im8Var.b.c.T0.size(); i11++) {
                                    zyc zycVar = (zyc) im8Var.b.c.T0.get(i11);
                                    if (zycVar.a == 4 && (mediaArea = zycVar.N) != null) {
                                        TLRPC.Reaction reaction2 = mediaArea.reaction;
                                        if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                            TLRPC.Document e2 = rn.e(jm8Var.g2, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id);
                                            if (e2 != null && (m1 = qh7.m1(e2)) != null && !hashSet2.contains(Long.valueOf(m1.id))) {
                                                hashSet2.add(Long.valueOf(m1.id));
                                                arrayList2.add(m1);
                                            }
                                        }
                                    }
                                }
                            }
                            CharSequence charSequence = im8Var.b.c.C0;
                            if ((charSequence instanceof Spanned) && (coVarArr = (co[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), co.class)) != null) {
                                for (co coVar : coVarArr) {
                                    TLRPC.Document document = coVar.document;
                                    if (document == null) {
                                        document = rn.e(jm8Var.g2, coVar.documentId);
                                    }
                                    if (document != null) {
                                        TLRPC.InputStickerSet m13 = qh7.m1(document);
                                        if (!hashSet2.contains(Long.valueOf(m13.id))) {
                                            hashSet2.add(Long.valueOf(m13.id));
                                            arrayList2.add(m13);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        int i12 = 0;
                        while (i12 < im8Var.a.entities.size()) {
                            TLRPC.MessageEntity messageEntity = im8Var.a.entities.get(i12);
                            if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                TLRPC.Document document2 = tL_messageEntityCustomEmoji.document;
                                if (document2 == null) {
                                    ab3Var7 = ab3Var5;
                                    document2 = rn.e(jm8Var.g2, tL_messageEntityCustomEmoji.document_id);
                                } else {
                                    ab3Var7 = ab3Var5;
                                }
                                if (document2 != null) {
                                    TLRPC.InputStickerSet m14 = qh7.m1(document2);
                                    if (!hashSet2.contains(Long.valueOf(m14.id))) {
                                        hashSet2.add(Long.valueOf(m14.id));
                                        arrayList2.add(m14);
                                    }
                                }
                            } else {
                                ab3Var7 = ab3Var5;
                            }
                            i12++;
                            ab3Var5 = ab3Var7;
                        }
                        ab3Var6 = ab3Var5;
                    }
                } else {
                    ab3Var6 = ab3Var5;
                    arrayList2 = arrayList;
                }
                boolean z10 = arrayList2 == null && !arrayList2.isEmpty();
                if (r21 == 0 || z10) {
                    ab3 ab3Var15 = ab3Var6;
                    l8 l8Var3 = new l8(d7c.B8, ab3Var15, context);
                    l8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(l8Var3, eff.o(-1, 8));
                    TLRPC.MessageMedia messageMedia3 = im8Var.a.media;
                    tLObject = messageMedia3.document;
                    if (tLObject == null) {
                        tLObject = messageMedia3.photo;
                    }
                    uqb uqbVar = new uqb(em8Var.r, jm8Var.g2, tLObject, im8Var.a, r21, arrayList2, ab3Var15);
                    uqbVar.setOnClickListener(new o46(em8Var, uqbVar, (byte) 22));
                    uqbVar.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(uqbVar, eff.o(-1, -2));
                }
                return;
            }
        } else {
            s(actionBarPopupWindow$ActionBarPopupWindowLayout, true);
            final String p = t48.p(jm8Var.f1, 0L, false);
            boolean k0 = NotificationsCustomSettingsActivity.k0(jm8Var.g2, jm8Var.f1);
            long j2 = jm8Var.f1;
            int i13 = jm8Var.g2;
            if (j2 > 0) {
                ?? b23 = cq7.w1(i13).b2(Long.valueOf(jm8Var.f1));
                chat = b23;
                O0 = null;
                user = b23;
            } else {
                O0 = cq7.w1(i13).O0(Long.valueOf(-jm8Var.f1));
                chat = O0;
                user = null;
            }
            String trim = user == null ? O0 == null ? "" : O0.title : lvc.k(user, true).trim();
            int indexOf = trim.indexOf(" ");
            if (indexOf > 0) {
                trim = trim.substring(0, indexOf);
            }
            final String str5 = trim;
            if (lvc.C(jm8Var.f1) || jm8Var.u0()) {
                b2 = 5;
                ab3Var8 = ab3Var11;
                em8Var = this;
            } else {
                if (k0) {
                    chat2 = O0;
                    j = 0;
                    c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_mute, uo6.M0(2131747428, null), false, ab3Var11);
                    final byte b6 = 0;
                    user2 = user;
                    z = false;
                    final TLRPC.Chat chat3 = chat;
                    View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: cm8
                        public final /* synthetic */ em8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b7 = b6;
                            String str6 = str5;
                            TLObject tLObject2 = chat3;
                            ab3 ab3Var16 = ab3Var11;
                            String str7 = p;
                            em8 em8Var2 = this.b;
                            switch (b7) {
                                case 0:
                                    jm8 jm8Var2 = em8Var2.x;
                                    cq7.w1(jm8Var2.g2).c4.edit().putBoolean("stories_" + str7, false).apply();
                                    t48.n(jm8Var2.g2).c0(jm8Var2.f1, 0L, true);
                                    u51 V = new b61(jm8Var2.G0, ab3Var16).V(Arrays.asList(tLObject2), cn.W2(uo6.a0("NotificationsStoryMutedHint", null, 2131747427, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    em8 em8Var3 = jm8Var2.X0;
                                    if (em8Var3 != null) {
                                        em8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    jm8 jm8Var3 = em8Var2.x;
                                    cq7.w1(jm8Var3.g2).c4.edit().putBoolean("stories_" + str7, true).apply();
                                    t48.n(jm8Var3.g2).c0(jm8Var3.f1, 0L, true);
                                    u51 V2 = new b61(jm8Var3.G0, ab3Var16).V(Arrays.asList(tLObject2), cn.W2(uo6.a0("NotificationsStoryUnmutedHint", null, 2131747424, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    em8 em8Var4 = jm8Var3.X0;
                                    if (em8Var4 != null) {
                                        em8Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    ab3Var8 = ab3Var11;
                    c6.setOnClickListener(onClickListener);
                    c6.setMultiline(false);
                } else {
                    chat2 = O0;
                    j = 0;
                    final TLRPC.Chat chat4 = chat;
                    z = false;
                    user2 = user;
                    c8 c7 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unmute, uo6.M0(2131747425, null), false, ab3Var11);
                    final byte b7 = 1;
                    View.OnClickListener onClickListener2 = new View.OnClickListener(this) { // from class: cm8
                        public final /* synthetic */ em8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b72 = b7;
                            String str6 = str5;
                            TLObject tLObject2 = chat4;
                            ab3 ab3Var16 = ab3Var11;
                            String str7 = p;
                            em8 em8Var2 = this.b;
                            switch (b72) {
                                case 0:
                                    jm8 jm8Var2 = em8Var2.x;
                                    cq7.w1(jm8Var2.g2).c4.edit().putBoolean("stories_" + str7, false).apply();
                                    t48.n(jm8Var2.g2).c0(jm8Var2.f1, 0L, true);
                                    u51 V = new b61(jm8Var2.G0, ab3Var16).V(Arrays.asList(tLObject2), cn.W2(uo6.a0("NotificationsStoryMutedHint", null, 2131747427, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    em8 em8Var3 = jm8Var2.X0;
                                    if (em8Var3 != null) {
                                        em8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    jm8 jm8Var3 = em8Var2.x;
                                    cq7.w1(jm8Var3.g2).c4.edit().putBoolean("stories_" + str7, true).apply();
                                    t48.n(jm8Var3.g2).c0(jm8Var3.f1, 0L, true);
                                    u51 V2 = new b61(jm8Var3.G0, ab3Var16).V(Arrays.asList(tLObject2), cn.W2(uo6.a0("NotificationsStoryUnmutedHint", null, 2131747424, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    em8 em8Var4 = jm8Var3.X0;
                                    if (em8Var4 != null) {
                                        em8Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    ab3Var8 = ab3Var11;
                    c7.setOnClickListener(onClickListener2);
                    c7.setMultiline(false);
                }
                i57.e0(jm8Var.g2).Q0(true);
                boolean z11 = (user2 == null || user2.contact || !i57.e0(jm8Var.g2).J(jm8Var.f1)) ? z : true;
                if (jm8Var.f1 > j) {
                    z2 = (user2 == null || !user2.contact) ? z : true;
                    if (user2 != null) {
                    }
                    z3 = z;
                } else {
                    TLRPC.Chat chat5 = chat2;
                    z2 = (chat5 == null || fh2.r0(chat5)) ? z : true;
                    if (chat5 != null) {
                    }
                    z3 = z;
                }
                if (z11) {
                    em8Var = this;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, uo6.M0(2131744201, null), false, ab3Var8).setOnClickListener(new zl8(em8Var, (byte) 3));
                } else {
                    em8Var = this;
                    if (z2) {
                        if (z3) {
                            b2 = 5;
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unarchive, uo6.M0(2131743363, null), false, ab3Var8).setOnClickListener(new zl8(em8Var, b2));
                        } else {
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_archive, uo6.M0(2131754106, null), false, ab3Var8).setOnClickListener(new zl8(em8Var, (byte) 4));
                        }
                    }
                }
                b2 = 5;
            }
            if (im8Var.f) {
                ab3Var9 = ab3Var8;
                final byte b8 = 1;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, uo6.M0(2131746786, null), false, ab3Var8).setOnClickListener(new View.OnClickListener(em8Var) { // from class: am8
                    public final /* synthetic */ em8 b;

                    {
                        this.b = em8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b62 = b8;
                        nvb nvbVar2 = nvbVar;
                        em8 em8Var2 = this.b;
                        switch (b62) {
                            case 0:
                                em8 em8Var3 = em8Var2.x.X0;
                                if (em8Var3 != null) {
                                    em8Var3.a();
                                }
                                nvbVar2.S();
                                break;
                            default:
                                em8 em8Var4 = em8Var2.x.X0;
                                if (em8Var4 != null) {
                                    em8Var4.a();
                                }
                                nvbVar2.S();
                                break;
                        }
                    }
                });
            } else {
                ab3Var9 = ab3Var8;
            }
            if (cq7.w1(jm8Var.g2).S3() || !im8Var.e) {
                i4 = R.drawable.msg_gallery_locked2;
            } else {
                boolean z12 = cq7.w1(jm8Var.g2).W3;
                int i14 = 2131743959;
                if (yuc.h(jm8Var.g2).p()) {
                    if (z12) {
                        i5 = R.drawable.menu_quality_sd;
                        i14 = 2131743962;
                    } else {
                        i5 = R.drawable.menu_quality_hd;
                    }
                    String M03 = uo6.M0(i14, null);
                    i4 = R.drawable.msg_gallery_locked2;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, M03, false, ab3Var10).setOnClickListener(new x6(b2, jm8Var, z12));
                } else {
                    i4 = R.drawable.msg_gallery_locked2;
                    Drawable drawable = jm8Var.getContext().getDrawable(i4);
                    drawable.setColorFilter(new PorterDuffColorFilter(mr2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                    zk8 zk8Var = new zk8(jm8Var.getContext().getDrawable(R.drawable.menu_quality_hd2), drawable, (byte) 1);
                    int M = cn.M(24.0f);
                    int M2 = cn.M(24.0f);
                    zk8Var.e = M;
                    zk8Var.f = M2;
                    int M3 = cn.M(1.0f);
                    int i15 = -cn.M(2.0f);
                    zk8Var.s = M3;
                    zk8Var.w = i15;
                    c8 c8 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_quality_hd, uo6.M0(2131743959, null), false, ab3Var10);
                    c8.setOnClickListener(new rk8(jm8Var, (byte) 11));
                    c8.setIcon(zk8Var);
                }
            }
            if (jm8Var.G2 || !jm8Var.w2 || im8Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                ab3Var5 = ab3Var9;
            } else {
                if (yuc.h(jm8Var.g2).p()) {
                    ab3Var5 = ab3Var9;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_gallery, uo6.M0(2131745491, null), false, ab3Var5).setOnClickListener(new zl8(em8Var, (byte) 6));
                } else {
                    ab3Var5 = ab3Var9;
                    if (!cq7.w1(jm8Var.g2).S3()) {
                        Drawable drawable2 = context.getDrawable(i4);
                        drawable2.setColorFilter(new PorterDuffColorFilter(mr2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        zk8 zk8Var2 = new zk8(context.getDrawable(R.drawable.msg_gallery_locked1), drawable2, (byte) 2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        c8 c9 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_gallery, uo6.M0(2131745491, null), false, ab3Var5);
                        c9.setIcon(zk8Var2);
                        c9.setOnClickListener(new o75(em8Var, c9, nvbVar, (byte) 14));
                    }
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (!cq7.w1(jm8Var.g2).S3() && !jm8Var.h1) {
                jm8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout7);
            }
            if (jm8Var.y2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_link2, uo6.M0(2131751685, null), false, ab3Var5).setOnClickListener(new zl8(em8Var, (byte) 7));
            }
            if (jm8Var.y2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, uo6.M0(2131752925, null), false, ab3Var5).setOnClickListener(new zl8(em8Var, (byte) 8));
            }
            TL_stories.StoryItem storyItem12 = im8Var.a;
            if (storyItem12 != null) {
                if (storyItem12.translated && TextUtils.equals(storyItem12.translatedLng, onc.D0())) {
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_translate, uo6.M0(2131748946, null), false, ab3Var5).setOnClickListener(new zl8(em8Var, (byte) 9));
                } else {
                    yoc yocVar = cq7.w1(jm8Var.g2).o4;
                    TL_stories.StoryItem storyItem13 = im8Var.a;
                    yocVar.getClass();
                    if (storyItem13 != null && !TextUtils.isEmpty(storyItem13.caption) && !s24.d(storyItem13.caption) && ((storyItem13.detectedLng == null && storyItem13.translatedText != null && TextUtils.equals(storyItem13.translatedLng, onc.D0())) || ((str4 = storyItem13.detectedLng) != null && !yocVar.w(str4)))) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_translate, uo6.M0(2131743405, null), false, ab3Var5).setOnClickListener(new zl8(em8Var, (byte) 10));
                        em8Var.t(actionBarPopupWindow$ActionBarPopupWindowLayout8, im8Var.a);
                        if (!jm8Var.G2 && !lvc.C(jm8Var.f1) && !jm8Var.u0()) {
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, uo6.M0(2131745792, null), false, ab3Var5).setOnClickListener(new bm8(em8Var, nvbVar, ab3Var5));
                        }
                    }
                }
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            em8Var.t(actionBarPopupWindow$ActionBarPopupWindowLayout8, im8Var.a);
            if (!jm8Var.G2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, uo6.M0(2131745792, null), false, ab3Var5).setOnClickListener(new bm8(em8Var, nvbVar, ab3Var5));
            }
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        b = 1;
        arrayList = null;
        if (im8Var != null) {
        }
        if (im8Var == null) {
        }
        if (arrayList2 == null) {
        }
        if (r21 == 0) {
        }
        ab3 ab3Var152 = ab3Var6;
        l8 l8Var32 = new l8(d7c.B8, ab3Var152, context);
        l8Var32.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(l8Var32, eff.o(-1, 8));
        TLRPC.MessageMedia messageMedia32 = im8Var.a.media;
        tLObject = messageMedia32.document;
        if (tLObject == null) {
        }
        uqb uqbVar2 = new uqb(em8Var.r, jm8Var.g2, tLObject, im8Var.a, r21, arrayList2, ab3Var152);
        uqbVar2.setOnClickListener(new o46(em8Var, uqbVar2, (byte) 22));
        uqbVar2.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(uqbVar2, eff.o(-1, -2));
    }

    @Override // i9
    public final void k() {
        if (!this.c && !this.w[0]) {
            cn.g3(new vl8(this, (byte) 3));
        }
        jm8 jm8Var = this.x;
        jm8Var.X0 = null;
        jm8Var.W0 = null;
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        im8 im8Var;
        boolean z2 = this.f;
        jm8 jm8Var = this.x;
        if (!z2 || ((im8Var = jm8Var.s1) != null && im8Var.b != null)) {
            jm8Var.g3 = null;
            jm8Var.h3 = null;
            return;
        }
        Context context = jm8Var.getContext();
        iz8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
        final byte b = 0;
        final at4 at4Var = new at4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 19);
        ma7 ma7Var = new ma7((byte) 26);
        c8[] c8VarArr = new c8[5];
        ma7Var.d = c8VarArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
        ma7Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, uo6.M0(2131753710, null), false, null);
        c.setOnClickListener(new r90(swipeBack, (byte) 3));
        c.d(-328966, -328966);
        c.setSelectorColor(268435455);
        View b6Var = new b6(context, (byte) 8);
        b6Var.setMinimumWidth(cn.M(196.0f));
        b6Var.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
        if (uo6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = cn.M(8.0f);
        b6Var.setLayoutParams(layoutParams);
        x7 x7Var = new x7(context, null);
        ma7Var.c = x7Var;
        x7Var.setMinimumWidth(cn.M(196.0f));
        x7Var.setDrawShadow(false);
        x7Var.setBackgroundColor(-14540254);
        x7Var.setTextColor(-1);
        x7Var.setOnValueChange(new nc2(at4Var, (byte) 6));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(x7Var, eff.o(-1, 44));
        View b6Var2 = new b6(context, (byte) 9);
        b6Var2.setMinimumWidth(cn.M(196.0f));
        b6Var2.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
        if (uo6.a0) {
            layoutParams2.gravity = 5;
        }
        layoutParams2.width = -1;
        layoutParams2.height = cn.M(8.0f);
        b6Var2.setLayoutParams(layoutParams2);
        final byte b2 = 3;
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_0_2, uo6.M0(2131744716, null), false, null);
        c2.d(-328966, -328966);
        c2.setOnClickListener(new View.OnClickListener() { // from class: tl2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                at4 at4Var2 = at4Var;
                switch (b3) {
                    case 0:
                        at4Var2.k0(true, true, 0.2f);
                        break;
                    case 1:
                        at4Var2.k0(true, true, 0.5f);
                        break;
                    case 2:
                        at4Var2.k0(true, true, 1.0f);
                        break;
                    case 3:
                        at4Var2.k0(true, true, 1.5f);
                        break;
                    default:
                        at4Var2.k0(true, true, 2.0f);
                        break;
                }
            }
        });
        c2.setSelectorColor(268435455);
        c8VarArr[0] = c2;
        c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_slow, uo6.M0(2131744719, null), false, null);
        c3.d(-328966, -328966);
        final byte b3 = 1;
        c3.setOnClickListener(new View.OnClickListener() { // from class: tl2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                at4 at4Var2 = at4Var;
                switch (b32) {
                    case 0:
                        at4Var2.k0(true, true, 0.2f);
                        break;
                    case 1:
                        at4Var2.k0(true, true, 0.5f);
                        break;
                    case 2:
                        at4Var2.k0(true, true, 1.0f);
                        break;
                    case 3:
                        at4Var2.k0(true, true, 1.5f);
                        break;
                    default:
                        at4Var2.k0(true, true, 2.0f);
                        break;
                }
            }
        });
        c3.setSelectorColor(268435455);
        c8VarArr[1] = c3;
        c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_normal, uo6.M0(2131744720, null), false, null);
        c4.d(-328966, -328966);
        final byte b4 = 2;
        c4.setOnClickListener(new View.OnClickListener() { // from class: tl2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                at4 at4Var2 = at4Var;
                switch (b32) {
                    case 0:
                        at4Var2.k0(true, true, 0.2f);
                        break;
                    case 1:
                        at4Var2.k0(true, true, 0.5f);
                        break;
                    case 2:
                        at4Var2.k0(true, true, 1.0f);
                        break;
                    case 3:
                        at4Var2.k0(true, true, 1.5f);
                        break;
                    default:
                        at4Var2.k0(true, true, 2.0f);
                        break;
                }
            }
        });
        c4.setSelectorColor(268435455);
        c8VarArr[2] = c4;
        c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_fast, uo6.M0(2131744723, null), false, null);
        c5.d(-328966, -328966);
        c5.setOnClickListener(new View.OnClickListener() { // from class: tl2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                at4 at4Var2 = at4Var;
                switch (b32) {
                    case 0:
                        at4Var2.k0(true, true, 0.2f);
                        break;
                    case 1:
                        at4Var2.k0(true, true, 0.5f);
                        break;
                    case 2:
                        at4Var2.k0(true, true, 1.0f);
                        break;
                    case 3:
                        at4Var2.k0(true, true, 1.5f);
                        break;
                    default:
                        at4Var2.k0(true, true, 2.0f);
                        break;
                }
            }
        });
        c5.setSelectorColor(268435455);
        c8VarArr[3] = c5;
        c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_superfast, uo6.M0(2131744717, null), false, null);
        c6.d(-328966, -328966);
        final byte b5 = 4;
        c6.setOnClickListener(new View.OnClickListener() { // from class: tl2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                at4 at4Var2 = at4Var;
                switch (b32) {
                    case 0:
                        at4Var2.k0(true, true, 0.2f);
                        break;
                    case 1:
                        at4Var2.k0(true, true, 0.5f);
                        break;
                    case 2:
                        at4Var2.k0(true, true, 1.0f);
                        break;
                    case 3:
                        at4Var2.k0(true, true, 1.5f);
                        break;
                    default:
                        at4Var2.k0(true, true, 2.0f);
                        break;
                }
            }
        });
        c6.setSelectorColor(268435455);
        c8VarArr[4] = c6;
        jm8Var.g3 = ma7Var;
        ma7Var.H0(true, nvb.E1);
        Context context2 = jm8Var.getContext();
        ab3 ab3Var = this.d;
        c8 c8Var = new c8(0, ab3Var, context2, false, false);
        jm8Var.h3 = c8Var;
        c8Var.k(uo6.M0(2131744724, null), R.drawable.msg_speed, null);
        jm8Var.a1(true);
        jm8Var.h3.setMinimumWidth(cn.M(196.0f));
        jm8Var.h3.setRightIcon(R.drawable.msg_arrowright);
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(jm8Var.h3);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) jm8Var.h3.getLayoutParams();
        if (uo6.a0) {
            layoutParams3.gravity = 5;
        }
        layoutParams3.width = -1;
        layoutParams3.height = cn.M(48.0f);
        jm8Var.h3.setLayoutParams(layoutParams3);
        int b6 = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) jm8Var.g3.b);
        c8 c8Var2 = jm8Var.h3;
        c8Var2.T = new yl8(actionBarPopupWindow$ActionBarPopupWindowLayout, b6, (byte) 0);
        c8Var2.setOnClickListener(new zl8(this, (byte) 2));
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        if (z) {
            l8 l8Var = new l8(d7c.B8, ab3Var, jm8Var.getContext());
            l8Var.setTag(R.id.fit_width_tag, 1);
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, eff.o(-1, 8));
        }
    }

    public final void t(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat O0;
        jm8 jm8Var = this.x;
        if (!jm8Var.h1 || storyItem == null || (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) || (O0 = cq7.w1(jm8Var.g2).O0(Long.valueOf(-jm8Var.f1))) == null) {
            return;
        }
        TLRPC.ChatFull P0 = cq7.w1(jm8Var.g2).P0(O0.id);
        if (P0 == null) {
            P0 = qs7.a0(jm8Var.g2).H0(O0.id, true, new CountDownLatch(1), false, false, 0);
        }
        if (P0 == null || !P0.can_view_stats) {
            return;
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stats, uo6.M0(2131742988, null), false, this.d).setOnClickListener(new xh((Object) this, (Object) storyItem, (Object) this.e, (Object) O0, (byte) 14));
    }
}
