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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class qg8 extends i9 {
    public boolean c;
    public final /* synthetic */ n83 d;
    public final /* synthetic */ qob e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ tg8 s;
    public final /* synthetic */ boolean[] w;
    public final /* synthetic */ vg8 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qg8(vg8 vg8Var, Context context, n83 n83Var, n83 n83Var2, qob qobVar, boolean z, boolean z2, boolean z3, Context context2, tg8 tg8Var, boolean[] zArr) {
        super(context, n83Var, true);
        this.x = vg8Var;
        this.d = n83Var2;
        this.e = qobVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = tg8Var;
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
        n83 n83Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        TL_stories.StoryItem storyItem2;
        TL_stories.StoryItem storyItem3;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3;
        TL_stories.StoryItem storyItem4;
        n83 n83Var2;
        n83 n83Var3;
        String M0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4;
        final qg8 qg8Var;
        n83 n83Var4;
        String str;
        int i;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5;
        n83 n83Var5;
        ArrayList arrayList;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6;
        byte b;
        eh6 eh6Var;
        TLRPC.GroupCall groupCall;
        eh6 eh6Var2;
        String str2;
        String M02;
        int i2;
        String str3;
        int i3;
        ?? r21;
        n83 n83Var6;
        ArrayList arrayList2;
        TLObject tLObject;
        hkb hkbVar;
        bn[] bnVarArr;
        TL_stories.MediaArea mediaArea;
        TLRPC.InputStickerSet m1;
        ArrayList<TLRPC.MessageEntity> arrayList3;
        n83 n83Var7;
        TLRPC.InputStickerSet m12;
        TL_stories.StoryItem storyItem5;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        TLRPC.Chat M03;
        TLRPC.Chat chat;
        TLRPC.User user;
        byte b2;
        n83 n83Var8;
        n83 n83Var9;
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
        vg8 vg8Var = this.x;
        n83 n83Var10 = vg8Var.c0;
        ug8 ug8Var = vg8Var.p1;
        boolean z4 = this.h;
        Context context = this.r;
        final qob qobVar = this.e;
        final n83 n83Var11 = this.d;
        if (z4 || ug8Var.b != null) {
            TL_stories.StoryItem storyItem6 = ug8Var.a;
            if (ug8Var.b != null) {
                storyItem = storyItem6;
                n83Var = n83Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_cancel, wi6.M0(2131752564, null), false, n83Var11).setOnClickListener(new lg8(this, (byte) 0));
            } else {
                storyItem = storyItem6;
                n83Var = n83Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (storyItem == null) {
                return;
            }
            if (!(vg8Var.d1 || vg8Var.t1.g(vg8Var.c1)) || ug8Var.f || (storyItem2 = ug8Var.a) == null) {
                storyItem3 = storyItem;
            } else {
                HashSet hashSet = storyItem2.albums != null ? new HashSet(storyItem2.albums) : new HashSet();
                g16 g16Var = new g16(actionBarPopupWindow$ActionBarPopupWindowLayout2, n83Var);
                g16Var.b(R.drawable.ic_ab_back, wi6.M0(2131753742, null), new ty2(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 1), false);
                g16Var.k();
                storyItem3 = storyItem;
                nhb A = vg8Var.getStoriesController().A(vg8Var.c1, true);
                nhb A2 = vg8Var.t1.A(vg8Var.c1, false);
                boolean z5 = A2 != null && A2.a();
                w38 w38Var = new w38((Object) this, (Object) n83Var, (Object) storyItem2, (byte) 11);
                n83 n83Var12 = n83Var;
                n83Var = n83Var12;
                g16.e(g16Var, A, hashSet, z5, w38Var, new pv0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) n83Var12, (byte) 16));
                int b3 = actionBarPopupWindow$ActionBarPopupWindowLayout2.b(g16Var.I);
                c8 c8Var = new c8(0, n83Var, vg8Var.getContext(), false, false);
                vg8Var.f3 = c8Var;
                c8Var.k(wi6.M0(2131744286, null), R.drawable.menu_album_add, null);
                c8 c8Var2 = vg8Var.f3;
                c8Var2.Q = new kg8(actionBarPopupWindow$ActionBarPopupWindowLayout2, b3, (byte) 1);
                c8Var2.setOnClickListener(new lg8(this, (byte) 15));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(vg8Var.f3);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.c = true;
                l8 l8Var = new l8(p0c.B8, n83Var, vg8Var.getContext());
                l8Var.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(l8Var, n6f.o(-1, 8));
            }
            byte b4 = 13;
            if (vg8Var.d1) {
                storyItem4 = storyItem3;
                boolean isEmpty = storyItem4.privacy.isEmpty();
                int i6 = vg8Var.d2;
                zlb zlbVar = isEmpty ? new zlb(3, i6, new ArrayList()) : new zlb(i6, storyItem4.privacy);
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                n83Var2 = n83Var;
                c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_view_file, wi6.M0(2131742252, null), false, n83Var2);
                c.setSubtext(zlbVar.toString());
                c.setOnClickListener(new p25(this, zlbVar, storyItem4, b4));
                c.setItemHeight(56);
            } else {
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                storyItem4 = storyItem3;
                n83Var2 = n83Var;
            }
            r(actionBarPopupWindow$ActionBarPopupWindowLayout3, false);
            if (vg8Var.d1 || this.f) {
                l8 l8Var2 = new l8(p0c.B8, n83Var2, vg8Var.getContext());
                l8Var2.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout3.a(l8Var2, n6f.o(-1, 8));
            }
            if (!vg8Var.D2 && !ug8Var.f && ((vg8Var.u0() || pk7.u1(vg8Var.d2).n5()) && this.n)) {
                c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_edit, wi6.M0(vg8Var.u0() ? 2131751244 : 2131751176, null), false, n83Var2);
                vg8Var.T0 = c2;
                n83 n83Var13 = n83Var2;
                n83Var2 = n83Var13;
                c2.setOnClickListener(new hi(this, n83Var13, this.r, qobVar, this.s, (byte) 12));
                if (vg8Var.t1.L(vg8Var.c1) && ug8Var.e && !hqa.b()) {
                    vg8Var.T0.setAlpha(0.5f);
                }
            }
            TL_stories.StoryItem storyItem7 = ug8Var.a;
            if (storyItem7 == null || !ug8Var.e || ug8Var.f || !(storyItem7.pinned || vg8Var.v0())) {
                n83Var3 = n83Var2;
            } else {
                n83Var3 = n83Var2;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_cover_stories, wi6.M0(2131744152, null), false, n83Var2).setOnClickListener(new hi(this, this.r, storyItem4, qobVar, this.s, (byte) 13));
            }
            if ((vg8Var.d1 || (vg8Var.e1 && pk7.u1(vg8Var.d2).Q1().g(storyItem4.dialogId))) && !ug8Var.f) {
                boolean z6 = storyItem4.pinned;
                boolean z7 = !z6;
                if (vg8Var.d1) {
                    if (z6) {
                        str = null;
                        i = 2131754122;
                    } else {
                        i = 2131745499;
                        str = null;
                    }
                    M0 = wi6.M0(i, str);
                } else {
                    M0 = wi6.M0(!z6 ? 2131745500 : 2131745904, null);
                }
                n83 n83Var14 = n83Var3;
                c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !z6 ? R.drawable.msg_save_story : R.drawable.menu_unsave_story, M0, false, n83Var14);
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                u93 u93Var = new u93(this, storyItem4, z7, n83Var14, (byte) 5);
                qg8Var = this;
                n83Var4 = n83Var14;
                c3.setOnClickListener(u93Var);
            } else {
                qg8Var = this;
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                n83Var4 = n83Var3;
            }
            qg8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout4, storyItem4);
            if (vg8Var.D2 || ug8Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                n83Var5 = n83Var4;
            } else {
                if (ug8Var.e) {
                    i3 = 2131745498;
                    str3 = null;
                } else {
                    str3 = null;
                    i3 = 2131745529;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                n83Var5 = n83Var4;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_gallery, wi6.M0(i3, str3), false, n83Var5).setOnClickListener(new lg8(qg8Var, (byte) 11));
            }
            if (!pk7.u1(vg8Var.d2).P3() && !ug8Var.f && !vg8Var.e1) {
                vg8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout5);
            }
            if (vg8Var.e1 && vg8Var.v2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_link, wi6.M0(2131751718, null), false, n83Var5).setOnClickListener(new lg8(qg8Var, (byte) 12));
            }
            if (vg8Var.v2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, wi6.M0(2131752957, null), false, n83Var5).setOnClickListener(new lg8(qg8Var, b4));
            }
            TL_stories.StoryItem storyItem8 = ug8Var.a;
            if (storyItem8 != null) {
                TLRPC.MessageMedia messageMedia2 = storyItem8.media;
                if ((messageMedia2 instanceof TLRPC.TL_messageMediaVideoStream) && (eh6Var2 = eh6.N) != null && eh6Var2.i(((TLRPC.TL_messageMediaVideoStream) messageMedia2).call)) {
                    eh6 eh6Var3 = eh6.N;
                    boolean z8 = eh6Var3 != null && eh6Var3.r();
                    if (z8) {
                        str2 = null;
                        M02 = wi6.M0(2131743326, null);
                        i2 = R.drawable.msg_voice_unmuted;
                    } else {
                        str2 = null;
                        M02 = wi6.M0(2131747976, null);
                        i2 = R.drawable.msg_voice_muted;
                    }
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i2, M02, false, n83Var5).setOnClickListener(new x6((byte) 6, qg8Var, z8));
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_camera_retake, wi6.M0(2131754747, str2), false, n83Var5).setOnClickListener(new lg8(qg8Var, (byte) 14));
                }
            }
            if (ug8Var.f) {
                final byte b5 = 0;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, wi6.M0(2131746814, null), false, n83Var5).setOnClickListener(new View.OnClickListener(qg8Var) { // from class: mg8
                    public final /* synthetic */ qg8 b;

                    {
                        this.b = qg8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b5;
                        qob qobVar2 = qobVar;
                        qg8 qg8Var2 = this.b;
                        switch (b6) {
                            case 0:
                                qg8 qg8Var3 = qg8Var2.x.U0;
                                if (qg8Var3 != null) {
                                    qg8Var3.a();
                                }
                                qobVar2.S();
                                break;
                            default:
                                qg8 qg8Var4 = qg8Var2.x.U0;
                                if (qg8Var4 != null) {
                                    qg8Var4.a();
                                }
                                qobVar2.S();
                                break;
                        }
                    }
                });
            }
            if (ug8Var.f && (vg8Var.c1 == znc.h(vg8Var.d2).e() || bf2.w(14, pk7.u1(vg8Var.d2).M0(Long.valueOf(-vg8Var.c1))) || ((eh6Var = qobVar.B0) != null && ug8Var.i(eh6Var.j()) && (groupCall = qobVar.B0.s) != null && groupCall.creator))) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_settings_old, wi6.M0(2131748459, null), false, n83Var5).setOnClickListener(new ng8(qg8Var, n83Var5, qobVar, (byte) 0));
            }
            if (ug8Var.f) {
                c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_remove, wi6.M0(2131748489, null), false, n83Var5);
                int i7 = p0c.k7;
                c4.i(0.12f, i7);
                c4.d(n83Var5.h(i7), n83Var5.h(i7));
                c4.setOnClickListener(new ng8(qg8Var, n83Var5, qobVar, (byte) 1));
            }
            if (!ug8Var.f) {
                if (!vg8Var.d1) {
                    yhb Q1 = pk7.u1(vg8Var.d2).Q1();
                    TL_stories.StoryItem storyItem9 = ug8Var.a;
                    int i8 = Q1.a;
                    if (storyItem9 != null) {
                        if (storyItem9.dialogId != znc.h(i8).e()) {
                            if (storyItem9.dialogId > 0) {
                                TLRPC.User Z1 = pk7.u1(i8).Z1(Long.valueOf(storyItem9.dialogId));
                                if (Z1 != null) {
                                    if (Z1.bot) {
                                    }
                                }
                            }
                            if (storyItem9.dialogId < 0) {
                                TLRPC.Chat M04 = pk7.u1(i8).M0(Long.valueOf(-storyItem9.dialogId));
                                if (M04 != null) {
                                    if (!M04.creator) {
                                        boolean z9 = storyItem9.out;
                                        if (z9) {
                                            TLRPC.TL_chatAdminRights tL_chatAdminRights = M04.admin_rights;
                                            if (tL_chatAdminRights != null) {
                                                if (!tL_chatAdminRights.post_stories) {
                                                }
                                            }
                                        }
                                        if (!z9) {
                                            TLRPC.TL_chatAdminRights tL_chatAdminRights2 = M04.admin_rights;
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
                c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, R.drawable.msg_delete, wi6.M0(2131751554, null), false, n83Var5);
                int i9 = p0c.k7;
                c5.i(0.12f, i9);
                c5.d(n83Var5.h(i9), n83Var5.h(i9));
                b = 1;
                c5.setOnClickListener(new lg8(qg8Var, b));
                r21 = (ug8Var != null || (storyItem5 = ug8Var.a) == null || (messageMedia = storyItem5.media) == null || (!fc7.f3(messageMedia.document) && ((photo = ug8Var.a.media.photo) == null || !photo.has_stickers))) ? 0 : b;
                if (ug8Var == null) {
                    HashSet hashSet2 = new HashSet();
                    arrayList2 = new ArrayList();
                    TL_stories.StoryItem storyItem10 = ug8Var.a;
                    if (storyItem10 != null && storyItem10.media_areas != null) {
                        for (int i10 = 0; i10 < ug8Var.a.media_areas.size(); i10++) {
                            TL_stories.MediaArea mediaArea2 = ug8Var.a.media_areas.get(i10);
                            if (mediaArea2 instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                                TLRPC.Reaction reaction = mediaArea2.reaction;
                                if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                                    TLRPC.Document e = qm.e(vg8Var.d2, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
                                    if (e != null && (m12 = fc7.m1(e)) != null && !hashSet2.contains(Long.valueOf(m12.id))) {
                                        hashSet2.add(Long.valueOf(m12.id));
                                        arrayList2.add(m12);
                                    }
                                }
                            }
                        }
                    }
                    TL_stories.StoryItem storyItem11 = ug8Var.a;
                    if (storyItem11 == null || (arrayList3 = storyItem11.entities) == null || arrayList3.isEmpty()) {
                        n83Var6 = n83Var5;
                        xhb xhbVar = ug8Var.b;
                        if (xhbVar != null && (hkbVar = xhbVar.c) != null) {
                            if (hkbVar.T0 != null) {
                                for (int i11 = 0; i11 < ug8Var.b.c.T0.size(); i11++) {
                                    dsc dscVar = (dsc) ug8Var.b.c.T0.get(i11);
                                    if (dscVar.a == 4 && (mediaArea = dscVar.N) != null) {
                                        TLRPC.Reaction reaction2 = mediaArea.reaction;
                                        if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                            TLRPC.Document e2 = qm.e(vg8Var.d2, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id);
                                            if (e2 != null && (m1 = fc7.m1(e2)) != null && !hashSet2.contains(Long.valueOf(m1.id))) {
                                                hashSet2.add(Long.valueOf(m1.id));
                                                arrayList2.add(m1);
                                            }
                                        }
                                    }
                                }
                            }
                            CharSequence charSequence = ug8Var.b.c.C0;
                            if ((charSequence instanceof Spanned) && (bnVarArr = (bn[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), bn.class)) != null) {
                                for (bn bnVar : bnVarArr) {
                                    TLRPC.Document document = bnVar.document;
                                    if (document == null) {
                                        document = qm.e(vg8Var.d2, bnVar.documentId);
                                    }
                                    if (document != null) {
                                        TLRPC.InputStickerSet m13 = fc7.m1(document);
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
                        while (i12 < ug8Var.a.entities.size()) {
                            TLRPC.MessageEntity messageEntity = ug8Var.a.entities.get(i12);
                            if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                TLRPC.Document document2 = tL_messageEntityCustomEmoji.document;
                                if (document2 == null) {
                                    n83Var7 = n83Var5;
                                    document2 = qm.e(vg8Var.d2, tL_messageEntityCustomEmoji.document_id);
                                } else {
                                    n83Var7 = n83Var5;
                                }
                                if (document2 != null) {
                                    TLRPC.InputStickerSet m14 = fc7.m1(document2);
                                    if (!hashSet2.contains(Long.valueOf(m14.id))) {
                                        hashSet2.add(Long.valueOf(m14.id));
                                        arrayList2.add(m14);
                                    }
                                }
                            } else {
                                n83Var7 = n83Var5;
                            }
                            i12++;
                            n83Var5 = n83Var7;
                        }
                        n83Var6 = n83Var5;
                    }
                } else {
                    n83Var6 = n83Var5;
                    arrayList2 = arrayList;
                }
                boolean z10 = arrayList2 == null && !arrayList2.isEmpty();
                if (r21 == 0 || z10) {
                    n83 n83Var15 = n83Var6;
                    l8 l8Var3 = new l8(p0c.B8, n83Var15, context);
                    l8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(l8Var3, n6f.o(-1, 8));
                    TLRPC.MessageMedia messageMedia3 = ug8Var.a.media;
                    tLObject = messageMedia3.document;
                    if (tLObject == null) {
                        tLObject = messageMedia3.photo;
                    }
                    zjb zjbVar = new zjb(qg8Var.r, vg8Var.d2, tLObject, ug8Var.a, r21, arrayList2, n83Var15);
                    zjbVar.setOnClickListener(new sy5(qg8Var, zjbVar, (byte) 22));
                    zjbVar.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(zjbVar, n6f.o(-1, -2));
                }
                return;
            }
        } else {
            r(actionBarPopupWindow$ActionBarPopupWindowLayout, true);
            final String p = vy7.p(vg8Var.c1, 0L, false);
            boolean d0 = NotificationsCustomSettingsActivity.d0(vg8Var.d2, vg8Var.c1);
            long j2 = vg8Var.c1;
            int i13 = vg8Var.d2;
            if (j2 > 0) {
                ?? Z12 = pk7.u1(i13).Z1(Long.valueOf(vg8Var.c1));
                chat = Z12;
                M03 = null;
                user = Z12;
            } else {
                M03 = pk7.u1(i13).M0(Long.valueOf(-vg8Var.c1));
                chat = M03;
                user = null;
            }
            String trim = user == null ? M03 == null ? "" : M03.title : moc.k(user, true).trim();
            int indexOf = trim.indexOf(" ");
            if (indexOf > 0) {
                trim = trim.substring(0, indexOf);
            }
            final String str5 = trim;
            if (moc.C(vg8Var.c1) || vg8Var.u0()) {
                b2 = 5;
                n83Var8 = n83Var11;
                qg8Var = this;
            } else {
                if (d0) {
                    chat2 = M03;
                    j = 0;
                    c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_mute, wi6.M0(2131747456, null), false, n83Var11);
                    final byte b6 = 0;
                    user2 = user;
                    z = false;
                    final TLRPC.Chat chat3 = chat;
                    View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: og8
                        public final /* synthetic */ qg8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b7 = b6;
                            String str6 = str5;
                            TLObject tLObject2 = chat3;
                            n83 n83Var16 = n83Var11;
                            String str7 = p;
                            qg8 qg8Var2 = this.b;
                            switch (b7) {
                                case 0:
                                    vg8 vg8Var2 = qg8Var2.x;
                                    pk7.u1(vg8Var2.d2).Z3.edit().putBoolean("stories_" + str7, false).apply();
                                    vy7.n(vg8Var2.d2).c0(vg8Var2.c1, 0L, true);
                                    b41 V = new j41(vg8Var2.D0, n83Var16).V(Arrays.asList(tLObject2), bm.W2(wi6.a0("NotificationsStoryMutedHint", null, 2131747455, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    qg8 qg8Var3 = vg8Var2.U0;
                                    if (qg8Var3 != null) {
                                        qg8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    vg8 vg8Var3 = qg8Var2.x;
                                    pk7.u1(vg8Var3.d2).Z3.edit().putBoolean("stories_" + str7, true).apply();
                                    vy7.n(vg8Var3.d2).c0(vg8Var3.c1, 0L, true);
                                    b41 V2 = new j41(vg8Var3.D0, n83Var16).V(Arrays.asList(tLObject2), bm.W2(wi6.a0("NotificationsStoryUnmutedHint", null, 2131747452, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    qg8 qg8Var4 = vg8Var3.U0;
                                    if (qg8Var4 != null) {
                                        qg8Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    n83Var8 = n83Var11;
                    c6.setOnClickListener(onClickListener);
                    c6.setMultiline(false);
                } else {
                    chat2 = M03;
                    j = 0;
                    final TLRPC.Chat chat4 = chat;
                    z = false;
                    user2 = user;
                    c8 c7 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unmute, wi6.M0(2131747453, null), false, n83Var11);
                    final byte b7 = 1;
                    View.OnClickListener onClickListener2 = new View.OnClickListener(this) { // from class: og8
                        public final /* synthetic */ qg8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b72 = b7;
                            String str6 = str5;
                            TLObject tLObject2 = chat4;
                            n83 n83Var16 = n83Var11;
                            String str7 = p;
                            qg8 qg8Var2 = this.b;
                            switch (b72) {
                                case 0:
                                    vg8 vg8Var2 = qg8Var2.x;
                                    pk7.u1(vg8Var2.d2).Z3.edit().putBoolean("stories_" + str7, false).apply();
                                    vy7.n(vg8Var2.d2).c0(vg8Var2.c1, 0L, true);
                                    b41 V = new j41(vg8Var2.D0, n83Var16).V(Arrays.asList(tLObject2), bm.W2(wi6.a0("NotificationsStoryMutedHint", null, 2131747455, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    qg8 qg8Var3 = vg8Var2.U0;
                                    if (qg8Var3 != null) {
                                        qg8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    vg8 vg8Var3 = qg8Var2.x;
                                    pk7.u1(vg8Var3.d2).Z3.edit().putBoolean("stories_" + str7, true).apply();
                                    vy7.n(vg8Var3.d2).c0(vg8Var3.c1, 0L, true);
                                    b41 V2 = new j41(vg8Var3.D0, n83Var16).V(Arrays.asList(tLObject2), bm.W2(wi6.a0("NotificationsStoryUnmutedHint", null, 2131747452, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    qg8 qg8Var4 = vg8Var3.U0;
                                    if (qg8Var4 != null) {
                                        qg8Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    n83Var8 = n83Var11;
                    c7.setOnClickListener(onClickListener2);
                    c7.setMultiline(false);
                }
                uz6.e0(vg8Var.d2).Q0(true);
                boolean z11 = (user2 == null || user2.contact || !uz6.e0(vg8Var.d2).J(vg8Var.c1)) ? z : true;
                if (vg8Var.c1 > j) {
                    z2 = (user2 == null || !user2.contact) ? z : true;
                    if (user2 != null) {
                    }
                    z3 = z;
                } else {
                    TLRPC.Chat chat5 = chat2;
                    z2 = (chat5 == null || bf2.r0(chat5)) ? z : true;
                    if (chat5 != null) {
                    }
                    z3 = z;
                }
                if (z11) {
                    qg8Var = this;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, wi6.M0(2131744229, null), false, n83Var8).setOnClickListener(new lg8(qg8Var, (byte) 3));
                } else {
                    qg8Var = this;
                    if (z2) {
                        if (z3) {
                            b2 = 5;
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unarchive, wi6.M0(2131743391, null), false, n83Var8).setOnClickListener(new lg8(qg8Var, b2));
                        } else {
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_archive, wi6.M0(2131754138, null), false, n83Var8).setOnClickListener(new lg8(qg8Var, (byte) 4));
                        }
                    }
                }
                b2 = 5;
            }
            if (ug8Var.f) {
                n83Var9 = n83Var8;
                final byte b8 = 1;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, wi6.M0(2131746814, null), false, n83Var8).setOnClickListener(new View.OnClickListener(qg8Var) { // from class: mg8
                    public final /* synthetic */ qg8 b;

                    {
                        this.b = qg8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b62 = b8;
                        qob qobVar2 = qobVar;
                        qg8 qg8Var2 = this.b;
                        switch (b62) {
                            case 0:
                                qg8 qg8Var3 = qg8Var2.x.U0;
                                if (qg8Var3 != null) {
                                    qg8Var3.a();
                                }
                                qobVar2.S();
                                break;
                            default:
                                qg8 qg8Var4 = qg8Var2.x.U0;
                                if (qg8Var4 != null) {
                                    qg8Var4.a();
                                }
                                qobVar2.S();
                                break;
                        }
                    }
                });
            } else {
                n83Var9 = n83Var8;
            }
            if (pk7.u1(vg8Var.d2).P3() || !ug8Var.e) {
                i4 = R.drawable.msg_gallery_locked2;
            } else {
                boolean z12 = pk7.u1(vg8Var.d2).T3;
                int i14 = 2131743987;
                if (znc.h(vg8Var.d2).p()) {
                    if (z12) {
                        i5 = R.drawable.menu_quality_sd;
                        i14 = 2131743990;
                    } else {
                        i5 = R.drawable.menu_quality_hd;
                    }
                    String M05 = wi6.M0(i14, null);
                    i4 = R.drawable.msg_gallery_locked2;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, M05, false, n83Var10).setOnClickListener(new x6(b2, vg8Var, z12));
                } else {
                    i4 = R.drawable.msg_gallery_locked2;
                    Drawable drawable = vg8Var.getContext().getDrawable(i4);
                    drawable.setColorFilter(new PorterDuffColorFilter(fp2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                    lf8 lf8Var = new lf8(vg8Var.getContext().getDrawable(R.drawable.menu_quality_hd2), drawable, (byte) 1);
                    int M = bm.M(24.0f);
                    int M2 = bm.M(24.0f);
                    lf8Var.e = M;
                    lf8Var.f = M2;
                    int M3 = bm.M(1.0f);
                    int i15 = -bm.M(2.0f);
                    lf8Var.s = M3;
                    lf8Var.w = i15;
                    c8 c8 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_quality_hd, wi6.M0(2131743987, null), false, n83Var10);
                    c8.setOnClickListener(new df8(vg8Var, (byte) 11));
                    c8.setIcon(lf8Var);
                }
            }
            if (vg8Var.D2 || !vg8Var.t2 || ug8Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                n83Var5 = n83Var9;
            } else {
                if (znc.h(vg8Var.d2).p()) {
                    n83Var5 = n83Var9;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_gallery, wi6.M0(2131745519, null), false, n83Var5).setOnClickListener(new lg8(qg8Var, (byte) 6));
                } else {
                    n83Var5 = n83Var9;
                    if (!pk7.u1(vg8Var.d2).P3()) {
                        Drawable drawable2 = context.getDrawable(i4);
                        drawable2.setColorFilter(new PorterDuffColorFilter(fp2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        lf8 lf8Var2 = new lf8(context.getDrawable(R.drawable.msg_gallery_locked1), drawable2, (byte) 2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        c8 c9 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_gallery, wi6.M0(2131745519, null), false, n83Var5);
                        c9.setIcon(lf8Var2);
                        c9.setOnClickListener(new p25(qg8Var, c9, qobVar, (byte) 14));
                    }
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (!pk7.u1(vg8Var.d2).P3() && !vg8Var.e1) {
                vg8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout7);
            }
            if (vg8Var.v2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_link2, wi6.M0(2131751718, null), false, n83Var5).setOnClickListener(new lg8(qg8Var, (byte) 7));
            }
            if (vg8Var.v2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, wi6.M0(2131752957, null), false, n83Var5).setOnClickListener(new lg8(qg8Var, (byte) 8));
            }
            TL_stories.StoryItem storyItem12 = ug8Var.a;
            if (storyItem12 != null) {
                if (storyItem12.translated && TextUtils.equals(storyItem12.translatedLng, qgc.D0())) {
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_translate, wi6.M0(2131748976, null), false, n83Var5).setOnClickListener(new lg8(qg8Var, (byte) 9));
                } else {
                    aic aicVar = pk7.u1(vg8Var.d2).l4;
                    TL_stories.StoryItem storyItem13 = ug8Var.a;
                    aicVar.getClass();
                    if (storyItem13 != null && !TextUtils.isEmpty(storyItem13.caption) && !sy3.d(storyItem13.caption) && ((storyItem13.detectedLng == null && storyItem13.translatedText != null && TextUtils.equals(storyItem13.translatedLng, qgc.D0())) || ((str4 = storyItem13.detectedLng) != null && !aicVar.w(str4)))) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_translate, wi6.M0(2131743433, null), false, n83Var5).setOnClickListener(new lg8(qg8Var, (byte) 10));
                        qg8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, ug8Var.a);
                        if (!vg8Var.D2 && !moc.C(vg8Var.c1) && !vg8Var.u0()) {
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, wi6.M0(2131745820, null), false, n83Var5).setOnClickListener(new ng8(qg8Var, qobVar, n83Var5));
                        }
                    }
                }
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            qg8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, ug8Var.a);
            if (!vg8Var.D2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, wi6.M0(2131745820, null), false, n83Var5).setOnClickListener(new ng8(qg8Var, qobVar, n83Var5));
            }
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        b = 1;
        arrayList = null;
        if (ug8Var != null) {
        }
        if (ug8Var == null) {
        }
        if (arrayList2 == null) {
        }
        if (r21 == 0) {
        }
        n83 n83Var152 = n83Var6;
        l8 l8Var32 = new l8(p0c.B8, n83Var152, context);
        l8Var32.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(l8Var32, n6f.o(-1, 8));
        TLRPC.MessageMedia messageMedia32 = ug8Var.a.media;
        tLObject = messageMedia32.document;
        if (tLObject == null) {
        }
        zjb zjbVar2 = new zjb(qg8Var.r, vg8Var.d2, tLObject, ug8Var.a, r21, arrayList2, n83Var152);
        zjbVar2.setOnClickListener(new sy5(qg8Var, zjbVar2, (byte) 22));
        zjbVar2.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(zjbVar2, n6f.o(-1, -2));
    }

    @Override // i9
    public final void k() {
        if (!this.c && !this.w[0]) {
            bm.g3(new hg8(this, (byte) 3));
        }
        vg8 vg8Var = this.x;
        vg8Var.U0 = null;
        vg8Var.T0 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        ug8 ug8Var;
        boolean z2 = this.f;
        vg8 vg8Var = this.x;
        if (!z2 || ((ug8Var = vg8Var.p1) != null && ug8Var.b != null)) {
            vg8Var.d3 = null;
            vg8Var.e3 = null;
            return;
        }
        Context context = vg8Var.getContext();
        tt8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
        final byte b = 0;
        final xq4 xq4Var = new xq4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 17);
        b57 b57Var = new b57((byte) 23);
        c8[] c8VarArr = new c8[5];
        b57Var.d = c8VarArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
        b57Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, wi6.M0(2131753742, null), false, null);
        c.setOnClickListener(new g80(swipeBack, (byte) 3));
        c.d(-328966, -328966);
        c.setSelectorColor(268435455);
        View b6Var = new b6(context, (byte) 8);
        b6Var.setMinimumWidth(bm.M(196.0f));
        b6Var.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
        if (wi6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = bm.M(8.0f);
        b6Var.setLayoutParams(layoutParams);
        x7 x7Var = new x7(context, null);
        b57Var.c = x7Var;
        x7Var.setMinimumWidth(bm.M(196.0f));
        x7Var.setDrawShadow(false);
        x7Var.setBackgroundColor(-14540254);
        x7Var.setTextColor(-1);
        x7Var.setOnValueChange(new ka2(xq4Var, (byte) 6));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(x7Var, n6f.o(-1, 44));
        View b6Var2 = new b6(context, (byte) 9);
        b6Var2.setMinimumWidth(bm.M(196.0f));
        b6Var2.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
        if (wi6.a0) {
            layoutParams2.gravity = 5;
        }
        layoutParams2.width = -1;
        layoutParams2.height = bm.M(8.0f);
        b6Var2.setLayoutParams(layoutParams2);
        final byte b2 = 3;
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_0_2, wi6.M0(2131744744, null), false, null);
        c2.d(-328966, -328966);
        c2.setOnClickListener(new View.OnClickListener() { // from class: pj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                xq4 xq4Var2 = xq4Var;
                switch (b3) {
                    case 0:
                        xq4Var2.k0(true, true, 0.2f);
                        break;
                    case 1:
                        xq4Var2.k0(true, true, 0.5f);
                        break;
                    case 2:
                        xq4Var2.k0(true, true, 1.0f);
                        break;
                    case 3:
                        xq4Var2.k0(true, true, 1.5f);
                        break;
                    default:
                        xq4Var2.k0(true, true, 2.0f);
                        break;
                }
            }
        });
        c2.setSelectorColor(268435455);
        c8VarArr[0] = c2;
        c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_slow, wi6.M0(2131744747, null), false, null);
        c3.d(-328966, -328966);
        final byte b3 = 1;
        c3.setOnClickListener(new View.OnClickListener() { // from class: pj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                xq4 xq4Var2 = xq4Var;
                switch (b32) {
                    case 0:
                        xq4Var2.k0(true, true, 0.2f);
                        break;
                    case 1:
                        xq4Var2.k0(true, true, 0.5f);
                        break;
                    case 2:
                        xq4Var2.k0(true, true, 1.0f);
                        break;
                    case 3:
                        xq4Var2.k0(true, true, 1.5f);
                        break;
                    default:
                        xq4Var2.k0(true, true, 2.0f);
                        break;
                }
            }
        });
        c3.setSelectorColor(268435455);
        c8VarArr[1] = c3;
        c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_normal, wi6.M0(2131744748, null), false, null);
        c4.d(-328966, -328966);
        final byte b4 = 2;
        c4.setOnClickListener(new View.OnClickListener() { // from class: pj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                xq4 xq4Var2 = xq4Var;
                switch (b32) {
                    case 0:
                        xq4Var2.k0(true, true, 0.2f);
                        break;
                    case 1:
                        xq4Var2.k0(true, true, 0.5f);
                        break;
                    case 2:
                        xq4Var2.k0(true, true, 1.0f);
                        break;
                    case 3:
                        xq4Var2.k0(true, true, 1.5f);
                        break;
                    default:
                        xq4Var2.k0(true, true, 2.0f);
                        break;
                }
            }
        });
        c4.setSelectorColor(268435455);
        c8VarArr[2] = c4;
        c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_fast, wi6.M0(2131744751, null), false, null);
        c5.d(-328966, -328966);
        c5.setOnClickListener(new View.OnClickListener() { // from class: pj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                xq4 xq4Var2 = xq4Var;
                switch (b32) {
                    case 0:
                        xq4Var2.k0(true, true, 0.2f);
                        break;
                    case 1:
                        xq4Var2.k0(true, true, 0.5f);
                        break;
                    case 2:
                        xq4Var2.k0(true, true, 1.0f);
                        break;
                    case 3:
                        xq4Var2.k0(true, true, 1.5f);
                        break;
                    default:
                        xq4Var2.k0(true, true, 2.0f);
                        break;
                }
            }
        });
        c5.setSelectorColor(268435455);
        c8VarArr[3] = c5;
        c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_superfast, wi6.M0(2131744745, null), false, null);
        c6.d(-328966, -328966);
        final byte b5 = 4;
        c6.setOnClickListener(new View.OnClickListener() { // from class: pj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                xq4 xq4Var2 = xq4Var;
                switch (b32) {
                    case 0:
                        xq4Var2.k0(true, true, 0.2f);
                        break;
                    case 1:
                        xq4Var2.k0(true, true, 0.5f);
                        break;
                    case 2:
                        xq4Var2.k0(true, true, 1.0f);
                        break;
                    case 3:
                        xq4Var2.k0(true, true, 1.5f);
                        break;
                    default:
                        xq4Var2.k0(true, true, 2.0f);
                        break;
                }
            }
        });
        c6.setSelectorColor(268435455);
        c8VarArr[4] = c6;
        vg8Var.d3 = b57Var;
        b57Var.B0(true, qob.B1);
        Context context2 = vg8Var.getContext();
        n83 n83Var = this.d;
        c8 c8Var = new c8(0, n83Var, context2, false, false);
        vg8Var.e3 = c8Var;
        c8Var.k(wi6.M0(2131744752, null), R.drawable.msg_speed, null);
        vg8Var.a1(true);
        vg8Var.e3.setMinimumWidth(bm.M(196.0f));
        vg8Var.e3.setRightIcon(R.drawable.msg_arrowright);
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(vg8Var.e3);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) vg8Var.e3.getLayoutParams();
        if (wi6.a0) {
            layoutParams3.gravity = 5;
        }
        layoutParams3.width = -1;
        layoutParams3.height = bm.M(48.0f);
        vg8Var.e3.setLayoutParams(layoutParams3);
        int b6 = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) vg8Var.d3.b);
        c8 c8Var2 = vg8Var.e3;
        c8Var2.Q = new kg8(actionBarPopupWindow$ActionBarPopupWindowLayout, b6, (byte) 0);
        c8Var2.setOnClickListener(new lg8(this, (byte) 2));
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        if (z) {
            l8 l8Var = new l8(p0c.B8, n83Var, vg8Var.getContext());
            l8Var.setTag(R.id.fit_width_tag, 1);
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, n6f.o(-1, 8));
        }
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat M0;
        vg8 vg8Var = this.x;
        if (!vg8Var.e1 || storyItem == null || (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) || (M0 = pk7.u1(vg8Var.d2).M0(Long.valueOf(-vg8Var.c1))) == null) {
            return;
        }
        TLRPC.ChatFull N0 = pk7.u1(vg8Var.d2).N0(M0.id);
        if (N0 == null) {
            N0 = en7.a0(vg8Var.d2).H0(M0.id, true, new CountDownLatch(1), false, false, 0);
        }
        if (N0 == null || !N0.can_view_stats) {
            return;
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stats, wi6.M0(2131743016, null), false, this.d).setOnClickListener(new wg((Object) this, (Object) storyItem, (Object) this.e, (Object) M0, (byte) 14));
    }
}
