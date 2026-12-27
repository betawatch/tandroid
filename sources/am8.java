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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class am8 extends i9 {
    public boolean c;
    public final /* synthetic */ ta3 d;
    public final /* synthetic */ gvb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ dm8 s;
    public final /* synthetic */ boolean[] w;
    public final /* synthetic */ fm8 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am8(fm8 fm8Var, Context context, ta3 ta3Var, ta3 ta3Var2, gvb gvbVar, boolean z, boolean z2, boolean z3, Context context2, dm8 dm8Var, boolean[] zArr) {
        super(context, ta3Var, true);
        this.x = fm8Var;
        this.d = ta3Var2;
        this.e = gvbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = dm8Var;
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
        ta3 ta3Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        TL_stories.StoryItem storyItem2;
        TL_stories.StoryItem storyItem3;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3;
        TL_stories.StoryItem storyItem4;
        ta3 ta3Var2;
        ta3 ta3Var3;
        String M0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4;
        final am8 am8Var;
        ta3 ta3Var4;
        String str;
        int i;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5;
        ta3 ta3Var5;
        ArrayList arrayList;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6;
        byte b;
        wm6 wm6Var;
        TLRPC.GroupCall groupCall;
        wm6 wm6Var2;
        String str2;
        String M02;
        int i2;
        String str3;
        int i3;
        ?? r21;
        ta3 ta3Var6;
        ArrayList arrayList2;
        TLObject tLObject;
        vqb vqbVar;
        ao[] aoVarArr;
        TL_stories.MediaArea mediaArea;
        TLRPC.InputStickerSet m1;
        ArrayList<TLRPC.MessageEntity> arrayList3;
        ta3 ta3Var7;
        TLRPC.InputStickerSet m12;
        TL_stories.StoryItem storyItem5;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        TLRPC.Chat O0;
        TLRPC.Chat chat;
        TLRPC.User user;
        byte b2;
        ta3 ta3Var8;
        ta3 ta3Var9;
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
        fm8 fm8Var = this.x;
        ta3 ta3Var10 = fm8Var.f0;
        em8 em8Var = fm8Var.s1;
        boolean z4 = this.h;
        Context context = this.r;
        final gvb gvbVar = this.e;
        final ta3 ta3Var11 = this.d;
        if (z4 || em8Var.b != null) {
            TL_stories.StoryItem storyItem6 = em8Var.a;
            if (em8Var.b != null) {
                storyItem = storyItem6;
                ta3Var = ta3Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_cancel, oo6.M0(2131752532, null), false, ta3Var11).setOnClickListener(new vl8(this, (byte) 0));
            } else {
                storyItem = storyItem6;
                ta3Var = ta3Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (storyItem == null) {
                return;
            }
            if (!(fm8Var.g1 || fm8Var.w1.g(fm8Var.f1)) || em8Var.f || (storyItem2 = em8Var.a) == null) {
                storyItem3 = storyItem;
            } else {
                HashSet hashSet = storyItem2.albums != null ? new HashSet(storyItem2.albums) : new HashSet();
                w66 w66Var = new w66(actionBarPopupWindow$ActionBarPopupWindowLayout2, ta3Var);
                w66Var.b(R.drawable.ic_ab_back, oo6.M0(2131753710, null), new u03(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 1), false);
                w66Var.k();
                storyItem3 = storyItem;
                cob A = fm8Var.getStoriesController().A(fm8Var.f1, true);
                cob A2 = fm8Var.w1.A(fm8Var.f1, false);
                boolean z5 = A2 != null && A2.a();
                h98 h98Var = new h98((Object) this, (Object) ta3Var, (Object) storyItem2, (byte) 11);
                ta3 ta3Var12 = ta3Var;
                ta3Var = ta3Var12;
                w66.e(w66Var, A, hashSet, z5, h98Var, new bx0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) ta3Var12, (byte) 16));
                int b3 = actionBarPopupWindow$ActionBarPopupWindowLayout2.b(w66Var.I);
                c8 c8Var = new c8(0, ta3Var, fm8Var.getContext(), false, false);
                fm8Var.i3 = c8Var;
                c8Var.k(oo6.M0(2131744258, null), R.drawable.menu_album_add, null);
                c8 c8Var2 = fm8Var.i3;
                c8Var2.T = new ul8(actionBarPopupWindow$ActionBarPopupWindowLayout2, b3, (byte) 1);
                c8Var2.setOnClickListener(new vl8(this, (byte) 15));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(fm8Var.i3);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.c = true;
                l8 l8Var = new l8(fqd.B8, ta3Var, fm8Var.getContext());
                l8Var.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(l8Var, hyg.o(-1, 8));
            }
            byte b4 = 13;
            if (fm8Var.g1) {
                storyItem4 = storyItem3;
                boolean isEmpty = storyItem4.privacy.isEmpty();
                int i6 = fm8Var.g2;
                osb osbVar = isEmpty ? new osb(3, i6, new ArrayList()) : new osb(i6, storyItem4.privacy);
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                ta3Var2 = ta3Var;
                c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_view_file, oo6.M0(2131742224, null), false, ta3Var2);
                c.setSubtext(osbVar.toString());
                c.setOnClickListener(new k75(this, osbVar, storyItem4, b4));
                c.setItemHeight(56);
            } else {
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                storyItem4 = storyItem3;
                ta3Var2 = ta3Var;
            }
            r(actionBarPopupWindow$ActionBarPopupWindowLayout3, false);
            if (fm8Var.g1 || this.f) {
                l8 l8Var2 = new l8(fqd.B8, ta3Var2, fm8Var.getContext());
                l8Var2.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout3.a(l8Var2, hyg.o(-1, 8));
            }
            if (!fm8Var.G2 && !em8Var.f && ((fm8Var.u0() || wp7.w1(fm8Var.g2).r5()) && this.n)) {
                c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_edit, oo6.M0(fm8Var.u0() ? 2131751211 : 2131751143, null), false, ta3Var2);
                fm8Var.W0 = c2;
                ta3 ta3Var13 = ta3Var2;
                ta3Var2 = ta3Var13;
                c2.setOnClickListener(new hj(this, ta3Var13, this.r, gvbVar, this.s, (byte) 12));
                if (fm8Var.w1.L(fm8Var.f1) && em8Var.e && !pwa.b()) {
                    fm8Var.W0.setAlpha(0.5f);
                }
            }
            TL_stories.StoryItem storyItem7 = em8Var.a;
            if (storyItem7 == null || !em8Var.e || em8Var.f || !(storyItem7.pinned || fm8Var.v0())) {
                ta3Var3 = ta3Var2;
            } else {
                ta3Var3 = ta3Var2;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_cover_stories, oo6.M0(2131744124, null), false, ta3Var2).setOnClickListener(new hj(this, this.r, storyItem4, gvbVar, this.s, (byte) 13));
            }
            if ((fm8Var.g1 || (fm8Var.h1 && wp7.w1(fm8Var.g2).S1().g(storyItem4.dialogId))) && !em8Var.f) {
                boolean z6 = storyItem4.pinned;
                boolean z7 = !z6;
                if (fm8Var.g1) {
                    if (z6) {
                        str = null;
                        i = 2131754090;
                    } else {
                        i = 2131745471;
                        str = null;
                    }
                    M0 = oo6.M0(i, str);
                } else {
                    M0 = oo6.M0(!z6 ? 2131745472 : 2131745876, null);
                }
                ta3 ta3Var14 = ta3Var3;
                c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !z6 ? R.drawable.msg_save_story : R.drawable.menu_unsave_story, M0, false, ta3Var14);
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                ac3 ac3Var = new ac3(this, storyItem4, z7, ta3Var14, (byte) 5);
                am8Var = this;
                ta3Var4 = ta3Var14;
                c3.setOnClickListener(ac3Var);
            } else {
                am8Var = this;
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                ta3Var4 = ta3Var3;
            }
            am8Var.t(actionBarPopupWindow$ActionBarPopupWindowLayout4, storyItem4);
            if (fm8Var.G2 || em8Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                ta3Var5 = ta3Var4;
            } else {
                if (em8Var.e) {
                    i3 = 2131745470;
                    str3 = null;
                } else {
                    str3 = null;
                    i3 = 2131745501;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                ta3Var5 = ta3Var4;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_gallery, oo6.M0(i3, str3), false, ta3Var5).setOnClickListener(new vl8(am8Var, (byte) 11));
            }
            if (!wp7.w1(fm8Var.g2).T3() && !em8Var.f && !fm8Var.h1) {
                fm8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout5);
            }
            if (fm8Var.h1 && fm8Var.y2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_link, oo6.M0(2131751685, null), false, ta3Var5).setOnClickListener(new vl8(am8Var, (byte) 12));
            }
            if (fm8Var.y2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, oo6.M0(2131752925, null), false, ta3Var5).setOnClickListener(new vl8(am8Var, b4));
            }
            TL_stories.StoryItem storyItem8 = em8Var.a;
            if (storyItem8 != null) {
                TLRPC.MessageMedia messageMedia2 = storyItem8.media;
                if ((messageMedia2 instanceof TLRPC.TL_messageMediaVideoStream) && (wm6Var2 = wm6.Q) != null && wm6Var2.i(((TLRPC.TL_messageMediaVideoStream) messageMedia2).call)) {
                    wm6 wm6Var3 = wm6.Q;
                    boolean z8 = wm6Var3 != null && wm6Var3.r();
                    if (z8) {
                        str2 = null;
                        M02 = oo6.M0(2131743298, null);
                        i2 = R.drawable.msg_voice_unmuted;
                    } else {
                        str2 = null;
                        M02 = oo6.M0(2131747948, null);
                        i2 = R.drawable.msg_voice_muted;
                    }
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i2, M02, false, ta3Var5).setOnClickListener(new x6((byte) 6, am8Var, z8));
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_camera_retake, oo6.M0(2131754747, str2), false, ta3Var5).setOnClickListener(new vl8(am8Var, (byte) 14));
                }
            }
            if (em8Var.f) {
                final byte b5 = 0;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, oo6.M0(2131746786, null), false, ta3Var5).setOnClickListener(new View.OnClickListener(am8Var) { // from class: wl8
                    public final /* synthetic */ am8 b;

                    {
                        this.b = am8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b5;
                        gvb gvbVar2 = gvbVar;
                        am8 am8Var2 = this.b;
                        switch (b6) {
                            case 0:
                                am8 am8Var3 = am8Var2.x.X0;
                                if (am8Var3 != null) {
                                    am8Var3.a();
                                }
                                gvbVar2.S();
                                break;
                            default:
                                am8 am8Var4 = am8Var2.x.X0;
                                if (am8Var4 != null) {
                                    am8Var4.a();
                                }
                                gvbVar2.S();
                                break;
                        }
                    }
                });
            }
            if (em8Var.f && (fm8Var.f1 == aee.h(fm8Var.g2).e() || xg2.w(14, wp7.w1(fm8Var.g2).O0(Long.valueOf(-fm8Var.f1))) || ((wm6Var = gvbVar.E0) != null && em8Var.i(wm6Var.j()) && (groupCall = gvbVar.E0.s) != null && groupCall.creator))) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_settings_old, oo6.M0(2131748429, null), false, ta3Var5).setOnClickListener(new xl8(am8Var, ta3Var5, gvbVar, (byte) 0));
            }
            if (em8Var.f) {
                c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_remove, oo6.M0(2131748459, null), false, ta3Var5);
                int i7 = fqd.k7;
                c4.i(0.12f, i7);
                c4.d(ta3Var5.h(i7), ta3Var5.h(i7));
                c4.setOnClickListener(new xl8(am8Var, ta3Var5, gvbVar, (byte) 1));
            }
            if (!em8Var.f) {
                if (!fm8Var.g1) {
                    nob S1 = wp7.w1(fm8Var.g2).S1();
                    TL_stories.StoryItem storyItem9 = em8Var.a;
                    int i8 = S1.a;
                    if (storyItem9 != null) {
                        if (storyItem9.dialogId != aee.h(i8).e()) {
                            if (storyItem9.dialogId > 0) {
                                TLRPC.User b22 = wp7.w1(i8).b2(Long.valueOf(storyItem9.dialogId));
                                if (b22 != null) {
                                    if (b22.bot) {
                                    }
                                }
                            }
                            if (storyItem9.dialogId < 0) {
                                TLRPC.Chat O02 = wp7.w1(i8).O0(Long.valueOf(-storyItem9.dialogId));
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
                c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, R.drawable.msg_delete, oo6.M0(2131751521, null), false, ta3Var5);
                int i9 = fqd.k7;
                c5.i(0.12f, i9);
                c5.d(ta3Var5.h(i9), ta3Var5.h(i9));
                b = 1;
                c5.setOnClickListener(new vl8(am8Var, b));
                r21 = (em8Var != null || (storyItem5 = em8Var.a) == null || (messageMedia = storyItem5.media) == null || (!hh7.h3(messageMedia.document) && ((photo = em8Var.a.media.photo) == null || !photo.has_stickers))) ? 0 : b;
                if (em8Var == null) {
                    HashSet hashSet2 = new HashSet();
                    arrayList2 = new ArrayList();
                    TL_stories.StoryItem storyItem10 = em8Var.a;
                    if (storyItem10 != null && storyItem10.media_areas != null) {
                        for (int i10 = 0; i10 < em8Var.a.media_areas.size(); i10++) {
                            TL_stories.MediaArea mediaArea2 = em8Var.a.media_areas.get(i10);
                            if (mediaArea2 instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                                TLRPC.Reaction reaction = mediaArea2.reaction;
                                if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                                    TLRPC.Document e = pn.e(fm8Var.g2, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
                                    if (e != null && (m12 = hh7.m1(e)) != null && !hashSet2.contains(Long.valueOf(m12.id))) {
                                        hashSet2.add(Long.valueOf(m12.id));
                                        arrayList2.add(m12);
                                    }
                                }
                            }
                        }
                    }
                    TL_stories.StoryItem storyItem11 = em8Var.a;
                    if (storyItem11 == null || (arrayList3 = storyItem11.entities) == null || arrayList3.isEmpty()) {
                        ta3Var6 = ta3Var5;
                        mob mobVar = em8Var.b;
                        if (mobVar != null && (vqbVar = mobVar.c) != null) {
                            if (vqbVar.T0 != null) {
                                for (int i11 = 0; i11 < em8Var.b.c.T0.size(); i11++) {
                                    bie bieVar = (bie) em8Var.b.c.T0.get(i11);
                                    if (bieVar.a == 4 && (mediaArea = bieVar.N) != null) {
                                        TLRPC.Reaction reaction2 = mediaArea.reaction;
                                        if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                            TLRPC.Document e2 = pn.e(fm8Var.g2, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id);
                                            if (e2 != null && (m1 = hh7.m1(e2)) != null && !hashSet2.contains(Long.valueOf(m1.id))) {
                                                hashSet2.add(Long.valueOf(m1.id));
                                                arrayList2.add(m1);
                                            }
                                        }
                                    }
                                }
                            }
                            CharSequence charSequence = em8Var.b.c.C0;
                            if ((charSequence instanceof Spanned) && (aoVarArr = (ao[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ao.class)) != null) {
                                for (ao aoVar : aoVarArr) {
                                    TLRPC.Document document = aoVar.document;
                                    if (document == null) {
                                        document = pn.e(fm8Var.g2, aoVar.documentId);
                                    }
                                    if (document != null) {
                                        TLRPC.InputStickerSet m13 = hh7.m1(document);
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
                        while (i12 < em8Var.a.entities.size()) {
                            TLRPC.MessageEntity messageEntity = em8Var.a.entities.get(i12);
                            if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                TLRPC.Document document2 = tL_messageEntityCustomEmoji.document;
                                if (document2 == null) {
                                    ta3Var7 = ta3Var5;
                                    document2 = pn.e(fm8Var.g2, tL_messageEntityCustomEmoji.document_id);
                                } else {
                                    ta3Var7 = ta3Var5;
                                }
                                if (document2 != null) {
                                    TLRPC.InputStickerSet m14 = hh7.m1(document2);
                                    if (!hashSet2.contains(Long.valueOf(m14.id))) {
                                        hashSet2.add(Long.valueOf(m14.id));
                                        arrayList2.add(m14);
                                    }
                                }
                            } else {
                                ta3Var7 = ta3Var5;
                            }
                            i12++;
                            ta3Var5 = ta3Var7;
                        }
                        ta3Var6 = ta3Var5;
                    }
                } else {
                    ta3Var6 = ta3Var5;
                    arrayList2 = arrayList;
                }
                boolean z10 = arrayList2 == null && !arrayList2.isEmpty();
                if (r21 == 0 || z10) {
                    ta3 ta3Var15 = ta3Var6;
                    l8 l8Var3 = new l8(fqd.B8, ta3Var15, context);
                    l8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(l8Var3, hyg.o(-1, 8));
                    TLRPC.MessageMedia messageMedia3 = em8Var.a.media;
                    tLObject = messageMedia3.document;
                    if (tLObject == null) {
                        tLObject = messageMedia3.photo;
                    }
                    nqb nqbVar = new nqb(am8Var.r, fm8Var.g2, tLObject, em8Var.a, r21, arrayList2, ta3Var15);
                    nqbVar.setOnClickListener(new h46(am8Var, nqbVar, (byte) 22));
                    nqbVar.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(nqbVar, hyg.o(-1, -2));
                }
                return;
            }
        } else {
            r(actionBarPopupWindow$ActionBarPopupWindowLayout, true);
            final String p = o48.p(fm8Var.f1, 0L, false);
            boolean l0 = NotificationsCustomSettingsActivity.l0(fm8Var.g2, fm8Var.f1);
            long j2 = fm8Var.f1;
            int i13 = fm8Var.g2;
            if (j2 > 0) {
                ?? b23 = wp7.w1(i13).b2(Long.valueOf(fm8Var.f1));
                chat = b23;
                O0 = null;
                user = b23;
            } else {
                O0 = wp7.w1(i13).O0(Long.valueOf(-fm8Var.f1));
                chat = O0;
                user = null;
            }
            String trim = user == null ? O0 == null ? "" : O0.title : nee.k(user, true).trim();
            int indexOf = trim.indexOf(" ");
            if (indexOf > 0) {
                trim = trim.substring(0, indexOf);
            }
            final String str5 = trim;
            if (nee.C(fm8Var.f1) || fm8Var.u0()) {
                b2 = 5;
                ta3Var8 = ta3Var11;
                am8Var = this;
            } else {
                if (l0) {
                    chat2 = O0;
                    j = 0;
                    c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_mute, oo6.M0(2131747428, null), false, ta3Var11);
                    final byte b6 = 0;
                    user2 = user;
                    z = false;
                    final TLRPC.Chat chat3 = chat;
                    View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: yl8
                        public final /* synthetic */ am8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b7 = b6;
                            String str6 = str5;
                            TLObject tLObject2 = chat3;
                            ta3 ta3Var16 = ta3Var11;
                            String str7 = p;
                            am8 am8Var2 = this.b;
                            switch (b7) {
                                case 0:
                                    fm8 fm8Var2 = am8Var2.x;
                                    wp7.w1(fm8Var2.g2).c4.edit().putBoolean("stories_" + str7, false).apply();
                                    o48.n(fm8Var2.g2).c0(fm8Var2.f1, 0L, true);
                                    p51 V = new w51(fm8Var2.G0, ta3Var16).V(Arrays.asList(tLObject2), an.X2(oo6.a0("NotificationsStoryMutedHint", null, 2131747427, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    am8 am8Var3 = fm8Var2.X0;
                                    if (am8Var3 != null) {
                                        am8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    fm8 fm8Var3 = am8Var2.x;
                                    wp7.w1(fm8Var3.g2).c4.edit().putBoolean("stories_" + str7, true).apply();
                                    o48.n(fm8Var3.g2).c0(fm8Var3.f1, 0L, true);
                                    p51 V2 = new w51(fm8Var3.G0, ta3Var16).V(Arrays.asList(tLObject2), an.X2(oo6.a0("NotificationsStoryUnmutedHint", null, 2131747424, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    am8 am8Var4 = fm8Var3.X0;
                                    if (am8Var4 != null) {
                                        am8Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    ta3Var8 = ta3Var11;
                    c6.setOnClickListener(onClickListener);
                    c6.setMultiline(false);
                } else {
                    chat2 = O0;
                    j = 0;
                    final TLRPC.Chat chat4 = chat;
                    z = false;
                    user2 = user;
                    c8 c7 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unmute, oo6.M0(2131747425, null), false, ta3Var11);
                    final byte b7 = 1;
                    View.OnClickListener onClickListener2 = new View.OnClickListener(this) { // from class: yl8
                        public final /* synthetic */ am8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b72 = b7;
                            String str6 = str5;
                            TLObject tLObject2 = chat4;
                            ta3 ta3Var16 = ta3Var11;
                            String str7 = p;
                            am8 am8Var2 = this.b;
                            switch (b72) {
                                case 0:
                                    fm8 fm8Var2 = am8Var2.x;
                                    wp7.w1(fm8Var2.g2).c4.edit().putBoolean("stories_" + str7, false).apply();
                                    o48.n(fm8Var2.g2).c0(fm8Var2.f1, 0L, true);
                                    p51 V = new w51(fm8Var2.G0, ta3Var16).V(Arrays.asList(tLObject2), an.X2(oo6.a0("NotificationsStoryMutedHint", null, 2131747427, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    am8 am8Var3 = fm8Var2.X0;
                                    if (am8Var3 != null) {
                                        am8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    fm8 fm8Var3 = am8Var2.x;
                                    wp7.w1(fm8Var3.g2).c4.edit().putBoolean("stories_" + str7, true).apply();
                                    o48.n(fm8Var3.g2).c0(fm8Var3.f1, 0L, true);
                                    p51 V2 = new w51(fm8Var3.G0, ta3Var16).V(Arrays.asList(tLObject2), an.X2(oo6.a0("NotificationsStoryUnmutedHint", null, 2131747424, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    am8 am8Var4 = fm8Var3.X0;
                                    if (am8Var4 != null) {
                                        am8Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    ta3Var8 = ta3Var11;
                    c7.setOnClickListener(onClickListener2);
                    c7.setMultiline(false);
                }
                c57.e0(fm8Var.g2).Q0(true);
                boolean z11 = (user2 == null || user2.contact || !c57.e0(fm8Var.g2).J(fm8Var.f1)) ? z : true;
                if (fm8Var.f1 > j) {
                    z2 = (user2 == null || !user2.contact) ? z : true;
                    if (user2 != null) {
                    }
                    z3 = z;
                } else {
                    TLRPC.Chat chat5 = chat2;
                    z2 = (chat5 == null || xg2.r0(chat5)) ? z : true;
                    if (chat5 != null) {
                    }
                    z3 = z;
                }
                if (z11) {
                    am8Var = this;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, oo6.M0(2131744201, null), false, ta3Var8).setOnClickListener(new vl8(am8Var, (byte) 3));
                } else {
                    am8Var = this;
                    if (z2) {
                        if (z3) {
                            b2 = 5;
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unarchive, oo6.M0(2131743363, null), false, ta3Var8).setOnClickListener(new vl8(am8Var, b2));
                        } else {
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_archive, oo6.M0(2131754106, null), false, ta3Var8).setOnClickListener(new vl8(am8Var, (byte) 4));
                        }
                    }
                }
                b2 = 5;
            }
            if (em8Var.f) {
                ta3Var9 = ta3Var8;
                final byte b8 = 1;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, oo6.M0(2131746786, null), false, ta3Var8).setOnClickListener(new View.OnClickListener(am8Var) { // from class: wl8
                    public final /* synthetic */ am8 b;

                    {
                        this.b = am8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b62 = b8;
                        gvb gvbVar2 = gvbVar;
                        am8 am8Var2 = this.b;
                        switch (b62) {
                            case 0:
                                am8 am8Var3 = am8Var2.x.X0;
                                if (am8Var3 != null) {
                                    am8Var3.a();
                                }
                                gvbVar2.S();
                                break;
                            default:
                                am8 am8Var4 = am8Var2.x.X0;
                                if (am8Var4 != null) {
                                    am8Var4.a();
                                }
                                gvbVar2.S();
                                break;
                        }
                    }
                });
            } else {
                ta3Var9 = ta3Var8;
            }
            if (wp7.w1(fm8Var.g2).T3() || !em8Var.e) {
                i4 = R.drawable.msg_gallery_locked2;
            } else {
                boolean z12 = wp7.w1(fm8Var.g2).W3;
                int i14 = 2131743959;
                if (aee.h(fm8Var.g2).p()) {
                    if (z12) {
                        i5 = R.drawable.menu_quality_sd;
                        i14 = 2131743962;
                    } else {
                        i5 = R.drawable.menu_quality_hd;
                    }
                    String M03 = oo6.M0(i14, null);
                    i4 = R.drawable.msg_gallery_locked2;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, M03, false, ta3Var10).setOnClickListener(new x6(b2, fm8Var, z12));
                } else {
                    i4 = R.drawable.msg_gallery_locked2;
                    Drawable drawable = fm8Var.getContext().getDrawable(i4);
                    drawable.setColorFilter(new PorterDuffColorFilter(fr2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                    uk8 uk8Var = new uk8(fm8Var.getContext().getDrawable(R.drawable.menu_quality_hd2), drawable, (byte) 1);
                    int M = an.M(24.0f);
                    int M2 = an.M(24.0f);
                    uk8Var.e = M;
                    uk8Var.f = M2;
                    int M3 = an.M(1.0f);
                    int i15 = -an.M(2.0f);
                    uk8Var.s = M3;
                    uk8Var.w = i15;
                    c8 c8 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_quality_hd, oo6.M0(2131743959, null), false, ta3Var10);
                    c8.setOnClickListener(new mk8(fm8Var, (byte) 11));
                    c8.setIcon(uk8Var);
                }
            }
            if (fm8Var.G2 || !fm8Var.w2 || em8Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                ta3Var5 = ta3Var9;
            } else {
                if (aee.h(fm8Var.g2).p()) {
                    ta3Var5 = ta3Var9;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_gallery, oo6.M0(2131745491, null), false, ta3Var5).setOnClickListener(new vl8(am8Var, (byte) 6));
                } else {
                    ta3Var5 = ta3Var9;
                    if (!wp7.w1(fm8Var.g2).T3()) {
                        Drawable drawable2 = context.getDrawable(i4);
                        drawable2.setColorFilter(new PorterDuffColorFilter(fr2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        uk8 uk8Var2 = new uk8(context.getDrawable(R.drawable.msg_gallery_locked1), drawable2, (byte) 2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        c8 c9 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_gallery, oo6.M0(2131745491, null), false, ta3Var5);
                        c9.setIcon(uk8Var2);
                        c9.setOnClickListener(new k75(am8Var, c9, gvbVar, (byte) 14));
                    }
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (!wp7.w1(fm8Var.g2).T3() && !fm8Var.h1) {
                fm8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout7);
            }
            if (fm8Var.y2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_link2, oo6.M0(2131751685, null), false, ta3Var5).setOnClickListener(new vl8(am8Var, (byte) 7));
            }
            if (fm8Var.y2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, oo6.M0(2131752925, null), false, ta3Var5).setOnClickListener(new vl8(am8Var, (byte) 8));
            }
            TL_stories.StoryItem storyItem12 = em8Var.a;
            if (storyItem12 != null) {
                if (storyItem12.translated && TextUtils.equals(storyItem12.translatedLng, o6e.D0())) {
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_translate, oo6.M0(2131748946, null), false, ta3Var5).setOnClickListener(new vl8(am8Var, (byte) 9));
                } else {
                    z7e z7eVar = wp7.w1(fm8Var.g2).o4;
                    TL_stories.StoryItem storyItem13 = em8Var.a;
                    z7eVar.getClass();
                    if (storyItem13 != null && !TextUtils.isEmpty(storyItem13.caption) && !o24.d(storyItem13.caption) && ((storyItem13.detectedLng == null && storyItem13.translatedText != null && TextUtils.equals(storyItem13.translatedLng, o6e.D0())) || ((str4 = storyItem13.detectedLng) != null && !z7eVar.x(str4)))) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_translate, oo6.M0(2131743405, null), false, ta3Var5).setOnClickListener(new vl8(am8Var, (byte) 10));
                        am8Var.t(actionBarPopupWindow$ActionBarPopupWindowLayout8, em8Var.a);
                        if (!fm8Var.G2 && !nee.C(fm8Var.f1) && !fm8Var.u0()) {
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, oo6.M0(2131745792, null), false, ta3Var5).setOnClickListener(new xl8(am8Var, gvbVar, ta3Var5));
                        }
                    }
                }
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            am8Var.t(actionBarPopupWindow$ActionBarPopupWindowLayout8, em8Var.a);
            if (!fm8Var.G2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, oo6.M0(2131745792, null), false, ta3Var5).setOnClickListener(new xl8(am8Var, gvbVar, ta3Var5));
            }
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        b = 1;
        arrayList = null;
        if (em8Var != null) {
        }
        if (em8Var == null) {
        }
        if (arrayList2 == null) {
        }
        if (r21 == 0) {
        }
        ta3 ta3Var152 = ta3Var6;
        l8 l8Var32 = new l8(fqd.B8, ta3Var152, context);
        l8Var32.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(l8Var32, hyg.o(-1, 8));
        TLRPC.MessageMedia messageMedia32 = em8Var.a.media;
        tLObject = messageMedia32.document;
        if (tLObject == null) {
        }
        nqb nqbVar2 = new nqb(am8Var.r, fm8Var.g2, tLObject, em8Var.a, r21, arrayList2, ta3Var152);
        nqbVar2.setOnClickListener(new h46(am8Var, nqbVar2, (byte) 22));
        nqbVar2.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(nqbVar2, hyg.o(-1, -2));
    }

    @Override // i9
    public final void k() {
        if (!this.c && !this.w[0]) {
            an.h3(new rl8(this, (byte) 3));
        }
        fm8 fm8Var = this.x;
        fm8Var.X0 = null;
        fm8Var.W0 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        em8 em8Var;
        boolean z2 = this.f;
        fm8 fm8Var = this.x;
        if (!z2 || ((em8Var = fm8Var.s1) != null && em8Var.b != null)) {
            fm8Var.g3 = null;
            fm8Var.h3 = null;
            return;
        }
        Context context = fm8Var.getContext();
        dz8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
        final byte b = 0;
        final ts4 ts4Var = new ts4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 19);
        fa7 fa7Var = new fa7((byte) 26);
        c8[] c8VarArr = new c8[5];
        fa7Var.d = c8VarArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
        fa7Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, oo6.M0(2131753710, null), false, null);
        c.setOnClickListener(new p90(swipeBack, (byte) 3));
        c.d(-328966, -328966);
        c.setSelectorColor(268435455);
        View b6Var = new b6(context, (byte) 9);
        b6Var.setMinimumWidth(an.M(196.0f));
        b6Var.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
        if (oo6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = an.M(8.0f);
        b6Var.setLayoutParams(layoutParams);
        x7 x7Var = new x7(context, null);
        fa7Var.c = x7Var;
        x7Var.setMinimumWidth(an.M(196.0f));
        x7Var.setDrawShadow(false);
        x7Var.setBackgroundColor(-14540254);
        x7Var.setTextColor(-1);
        x7Var.setOnValueChange(new gc2(ts4Var, (byte) 6));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(x7Var, hyg.o(-1, 44));
        View b6Var2 = new b6(context, (byte) 10);
        b6Var2.setMinimumWidth(an.M(196.0f));
        b6Var2.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
        if (oo6.a0) {
            layoutParams2.gravity = 5;
        }
        layoutParams2.width = -1;
        layoutParams2.height = an.M(8.0f);
        b6Var2.setLayoutParams(layoutParams2);
        final byte b2 = 3;
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_0_2, oo6.M0(2131744716, null), false, null);
        c2.d(-328966, -328966);
        c2.setOnClickListener(new View.OnClickListener() { // from class: ll2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                ts4 ts4Var2 = ts4Var;
                switch (b3) {
                    case 0:
                        ts4Var2.Z(true, true, 0.2f);
                        break;
                    case 1:
                        ts4Var2.Z(true, true, 0.5f);
                        break;
                    case 2:
                        ts4Var2.Z(true, true, 1.0f);
                        break;
                    case 3:
                        ts4Var2.Z(true, true, 1.5f);
                        break;
                    default:
                        ts4Var2.Z(true, true, 2.0f);
                        break;
                }
            }
        });
        c2.setSelectorColor(268435455);
        c8VarArr[0] = c2;
        c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_slow, oo6.M0(2131744719, null), false, null);
        c3.d(-328966, -328966);
        final byte b3 = 1;
        c3.setOnClickListener(new View.OnClickListener() { // from class: ll2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                ts4 ts4Var2 = ts4Var;
                switch (b32) {
                    case 0:
                        ts4Var2.Z(true, true, 0.2f);
                        break;
                    case 1:
                        ts4Var2.Z(true, true, 0.5f);
                        break;
                    case 2:
                        ts4Var2.Z(true, true, 1.0f);
                        break;
                    case 3:
                        ts4Var2.Z(true, true, 1.5f);
                        break;
                    default:
                        ts4Var2.Z(true, true, 2.0f);
                        break;
                }
            }
        });
        c3.setSelectorColor(268435455);
        c8VarArr[1] = c3;
        c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_normal, oo6.M0(2131744720, null), false, null);
        c4.d(-328966, -328966);
        final byte b4 = 2;
        c4.setOnClickListener(new View.OnClickListener() { // from class: ll2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                ts4 ts4Var2 = ts4Var;
                switch (b32) {
                    case 0:
                        ts4Var2.Z(true, true, 0.2f);
                        break;
                    case 1:
                        ts4Var2.Z(true, true, 0.5f);
                        break;
                    case 2:
                        ts4Var2.Z(true, true, 1.0f);
                        break;
                    case 3:
                        ts4Var2.Z(true, true, 1.5f);
                        break;
                    default:
                        ts4Var2.Z(true, true, 2.0f);
                        break;
                }
            }
        });
        c4.setSelectorColor(268435455);
        c8VarArr[2] = c4;
        c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_fast, oo6.M0(2131744723, null), false, null);
        c5.d(-328966, -328966);
        c5.setOnClickListener(new View.OnClickListener() { // from class: ll2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                ts4 ts4Var2 = ts4Var;
                switch (b32) {
                    case 0:
                        ts4Var2.Z(true, true, 0.2f);
                        break;
                    case 1:
                        ts4Var2.Z(true, true, 0.5f);
                        break;
                    case 2:
                        ts4Var2.Z(true, true, 1.0f);
                        break;
                    case 3:
                        ts4Var2.Z(true, true, 1.5f);
                        break;
                    default:
                        ts4Var2.Z(true, true, 2.0f);
                        break;
                }
            }
        });
        c5.setSelectorColor(268435455);
        c8VarArr[3] = c5;
        c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_superfast, oo6.M0(2131744717, null), false, null);
        c6.d(-328966, -328966);
        final byte b5 = 4;
        c6.setOnClickListener(new View.OnClickListener() { // from class: ll2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                ts4 ts4Var2 = ts4Var;
                switch (b32) {
                    case 0:
                        ts4Var2.Z(true, true, 0.2f);
                        break;
                    case 1:
                        ts4Var2.Z(true, true, 0.5f);
                        break;
                    case 2:
                        ts4Var2.Z(true, true, 1.0f);
                        break;
                    case 3:
                        ts4Var2.Z(true, true, 1.5f);
                        break;
                    default:
                        ts4Var2.Z(true, true, 2.0f);
                        break;
                }
            }
        });
        c6.setSelectorColor(268435455);
        c8VarArr[4] = c6;
        fm8Var.g3 = fa7Var;
        fa7Var.K0(true, gvb.E1);
        Context context2 = fm8Var.getContext();
        ta3 ta3Var = this.d;
        c8 c8Var = new c8(0, ta3Var, context2, false, false);
        fm8Var.h3 = c8Var;
        c8Var.k(oo6.M0(2131744724, null), R.drawable.msg_speed, null);
        fm8Var.a1(true);
        fm8Var.h3.setMinimumWidth(an.M(196.0f));
        fm8Var.h3.setRightIcon(R.drawable.msg_arrowright);
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(fm8Var.h3);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) fm8Var.h3.getLayoutParams();
        if (oo6.a0) {
            layoutParams3.gravity = 5;
        }
        layoutParams3.width = -1;
        layoutParams3.height = an.M(48.0f);
        fm8Var.h3.setLayoutParams(layoutParams3);
        int b6 = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) fm8Var.g3.b);
        c8 c8Var2 = fm8Var.h3;
        c8Var2.T = new ul8(actionBarPopupWindow$ActionBarPopupWindowLayout, b6, (byte) 0);
        c8Var2.setOnClickListener(new vl8(this, (byte) 2));
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        if (z) {
            l8 l8Var = new l8(fqd.B8, ta3Var, fm8Var.getContext());
            l8Var.setTag(R.id.fit_width_tag, 1);
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, hyg.o(-1, 8));
        }
    }

    public final void t(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat O0;
        fm8 fm8Var = this.x;
        if (!fm8Var.h1 || storyItem == null || (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) || (O0 = wp7.w1(fm8Var.g2).O0(Long.valueOf(-fm8Var.f1))) == null) {
            return;
        }
        TLRPC.ChatFull P0 = wp7.w1(fm8Var.g2).P0(O0.id);
        if (P0 == null) {
            P0 = ms7.b0(fm8Var.g2).I0(O0.id, true, new CountDownLatch(1), false, false, 0);
        }
        if (P0 == null || !P0.can_view_stats) {
            return;
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stats, oo6.M0(2131742988, null), false, this.d).setOnClickListener(new wh((Object) this, (Object) storyItem, (Object) this.e, (Object) O0, (byte) 14));
    }
}
