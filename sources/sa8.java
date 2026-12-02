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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class sa8 extends f9 {
    public boolean c;
    public final /* synthetic */ d73 d;
    public final /* synthetic */ ohb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ wa8 s;
    public final /* synthetic */ boolean[] w;
    public final /* synthetic */ ya8 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa8(ya8 ya8Var, Context context, d73 d73Var, d73 d73Var2, ohb ohbVar, boolean z, boolean z2, boolean z3, Context context2, wa8 wa8Var, boolean[] zArr) {
        super(context, d73Var, true);
        this.x = ya8Var;
        this.d = d73Var2;
        this.e = ohbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = wa8Var;
        this.w = zArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:263:0x0148, code lost:
    
        if (r1.stories_hidden != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0134, code lost:
    
        if (r8.stories_hidden != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x014a, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x08fc, code lost:
    
        if (r2.bot_can_edit != false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x0927, code lost:
    
        if (r2.delete_stories != false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:430:0x0931, code lost:
    
        if (r0.delete_stories != false) goto L342;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x098a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0b38  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0aff  */
    /* JADX WARN: Type inference failed for: r1v145, types: [org.telegram.tgnet.TLRPC$User] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r22v4 */
    @Override // f9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        TL_stories.StoryItem storyItem;
        d73 d73Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        TL_stories.StoryItem storyItem2;
        xa8 xa8Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3;
        d73 d73Var2;
        d73 d73Var3;
        String M0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4;
        final sa8 sa8Var;
        d73 d73Var4;
        String str;
        int i;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5;
        d73 d73Var5;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6;
        ArrayList arrayList;
        byte b;
        cd6 cd6Var;
        TLRPC.GroupCall groupCall;
        cd6 cd6Var2;
        String str2;
        String M02;
        int i2;
        String str3;
        int i3;
        ?? r22;
        d73 d73Var6;
        Context context;
        ArrayList arrayList2;
        TLObject tLObject;
        ddb ddbVar;
        gm[] gmVarArr;
        d73 d73Var7;
        Context context2;
        TL_stories.MediaArea mediaArea;
        TLRPC.InputStickerSet i1;
        ArrayList<TLRPC.MessageEntity> arrayList3;
        TLRPC.InputStickerSet i12;
        TL_stories.StoryItem storyItem3;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        TLRPC.Chat M03;
        TLRPC.Chat chat;
        TLRPC.User user;
        byte b2;
        d73 d73Var8;
        d73 d73Var9;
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
        ya8 ya8Var = this.x;
        d73 d73Var10 = ya8Var.r0;
        xa8 xa8Var2 = ya8Var.E1;
        boolean z4 = this.h;
        Context context3 = this.r;
        final ohb ohbVar = this.e;
        final d73 d73Var11 = this.d;
        if (z4 || xa8Var2.b != null) {
            TL_stories.StoryItem storyItem4 = xa8Var2.a;
            if (xa8Var2.b != null) {
                storyItem = storyItem4;
                d73Var = d73Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_cancel, ue6.M0(2131752562, null), false, d73Var11).setOnClickListener(new na8(this, (byte) 0));
            } else {
                storyItem = storyItem4;
                d73Var = d73Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (storyItem == null) {
                return;
            }
            if (!(ya8Var.s1 || ya8Var.I1.g(ya8Var.r1)) || xa8Var2.f || (storyItem2 = xa8Var2.a) == null) {
                xa8Var = xa8Var2;
            } else {
                HashSet hashSet = storyItem2.albums != null ? new HashSet(storyItem2.albums) : new HashSet();
                hx5 hx5Var = new hx5(actionBarPopupWindow$ActionBarPopupWindowLayout2, d73Var);
                hx5Var.b(R.drawable.ic_ab_back, ue6.M0(2131753741, null), new jx2(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 1), false);
                hx5Var.k();
                xa8Var = xa8Var2;
                tab A = ya8Var.getStoriesController().A(ya8Var.r1, true);
                tab A2 = ya8Var.I1.A(ya8Var.r1, false);
                boolean z5 = A2 != null && A2.a();
                d73 d73Var12 = d73Var;
                d73Var = d73Var12;
                hx5.e(hx5Var, A, hashSet, z5, new la8(this, d73Var, storyItem2), new wu0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) d73Var12, (byte) 15));
                int b3 = actionBarPopupWindow$ActionBarPopupWindowLayout2.b(hx5Var.G);
                a8 a8Var = new a8(0, d73Var, ya8Var.getContext(), false, false);
                ya8Var.u3 = a8Var;
                a8Var.j(ue6.M0(2131744449, null), R.drawable.menu_album_add, null);
                a8 a8Var2 = ya8Var.u3;
                a8Var2.Q = new ma8(actionBarPopupWindow$ActionBarPopupWindowLayout2, b3, (byte) 1);
                a8Var2.setOnClickListener(new na8(this, (byte) 15));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(ya8Var.u3);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.c = true;
                j8 j8Var = new j8(etb.H8, d73Var, ya8Var.getContext());
                j8Var.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(j8Var, vxe.o(-1, 8));
            }
            byte b4 = 13;
            if (ya8Var.s1) {
                boolean isEmpty = storyItem.privacy.isEmpty();
                int i6 = ya8Var.s2;
                xeb xebVar = isEmpty ? new xeb(3, i6, new ArrayList()) : new xeb(i6, storyItem.privacy);
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                d73Var2 = d73Var;
                a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_view_file, ue6.M0(2131742423, null), false, d73Var2);
                c.setSubtext(xebVar.toString());
                c.setOnClickListener(new zy4(this, xebVar, storyItem, b4));
                c.setItemHeight(56);
            } else {
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                d73Var2 = d73Var;
            }
            r(actionBarPopupWindow$ActionBarPopupWindowLayout3, false);
            if (ya8Var.s1 || this.f) {
                j8 j8Var2 = new j8(etb.H8, d73Var2, ya8Var.getContext());
                j8Var2.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout3.a(j8Var2, vxe.o(-1, 8));
            }
            if (!ya8Var.S2 && !xa8Var.f && ((ya8Var.A0() || fg7.s1(ya8Var.s2).k5()) && this.n)) {
                a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_edit, ue6.M0(ya8Var.A0() ? 2131751245 : 2131751177, null), false, d73Var2);
                ya8Var.i1 = c2;
                d73 d73Var13 = d73Var2;
                d73Var2 = d73Var13;
                c2.setOnClickListener(new mh(this, d73Var13, this.r, ohbVar, this.s, (byte) 12));
                if (ya8Var.I1.L(ya8Var.r1) && xa8Var.e && !wja.b()) {
                    ya8Var.i1.setAlpha(0.5f);
                }
            }
            TL_stories.StoryItem storyItem5 = xa8Var.a;
            if (storyItem5 == null || !xa8Var.e || xa8Var.f || !(storyItem5.pinned || ya8Var.B0())) {
                d73Var3 = d73Var2;
            } else {
                d73Var3 = d73Var2;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_cover_stories, ue6.M0(2131744315, null), false, d73Var2).setOnClickListener(new mh(this, this.r, storyItem, ohbVar, this.s, (byte) 13));
            }
            if ((ya8Var.s1 || (ya8Var.t1 && fg7.s1(ya8Var.s2).O1().g(storyItem.dialogId))) && !xa8Var.f) {
                boolean z6 = storyItem.pinned;
                boolean z7 = !z6;
                if (ya8Var.s1) {
                    if (z6) {
                        str = null;
                        i = 2131754122;
                    } else {
                        i = 2131745624;
                        str = null;
                    }
                    M0 = ue6.M0(i, str);
                } else {
                    M0 = ue6.M0(!z6 ? 2131745625 : 2131746026, null);
                }
                d73 d73Var14 = d73Var3;
                a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !z6 ? R.drawable.msg_save_story : R.drawable.menu_unsave_story, M0, false, d73Var14);
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                k83 k83Var = new k83(this, storyItem, z7, d73Var14, (byte) 4);
                sa8Var = this;
                d73Var4 = d73Var14;
                c3.setOnClickListener(k83Var);
            } else {
                sa8Var = this;
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                d73Var4 = d73Var3;
            }
            sa8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout4, storyItem);
            if (ya8Var.S2 || xa8Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                d73Var5 = d73Var4;
            } else {
                if (xa8Var.e) {
                    i3 = 2131745623;
                    str3 = null;
                } else {
                    str3 = null;
                    i3 = 2131745654;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                d73Var5 = d73Var4;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_gallery, ue6.M0(i3, str3), false, d73Var5).setOnClickListener(new na8(sa8Var, (byte) 11));
            }
            if (!fg7.s1(ya8Var.s2).M3() && !xa8Var.f && !ya8Var.t1) {
                ya8Var.s0(actionBarPopupWindow$ActionBarPopupWindowLayout5);
            }
            if (ya8Var.t1 && ya8Var.K2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_link, ue6.M0(2131751719, null), false, d73Var5).setOnClickListener(new na8(sa8Var, (byte) 12));
            }
            if (ya8Var.K2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, ue6.M0(2131752955, null), false, d73Var5).setOnClickListener(new na8(sa8Var, b4));
            }
            TL_stories.StoryItem storyItem6 = xa8Var.a;
            if (storyItem6 != null) {
                TLRPC.MessageMedia messageMedia2 = storyItem6.media;
                if ((messageMedia2 instanceof TLRPC.TL_messageMediaVideoStream) && (cd6Var2 = cd6.N) != null && cd6Var2.i(((TLRPC.TL_messageMediaVideoStream) messageMedia2).call)) {
                    cd6 cd6Var3 = cd6.N;
                    boolean z8 = cd6Var3 != null && cd6Var3.r();
                    if (z8) {
                        str2 = null;
                        M02 = ue6.M0(2131743491, null);
                        i2 = R.drawable.msg_voice_unmuted;
                    } else {
                        str2 = null;
                        M02 = ue6.M0(2131748057, null);
                        i2 = R.drawable.msg_voice_muted;
                    }
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i2, M02, false, d73Var5).setOnClickListener(new v6((byte) 6, sa8Var, z8));
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_camera_retake, ue6.M0(2131754747, str2), false, d73Var5).setOnClickListener(new na8(sa8Var, (byte) 14));
                }
            }
            if (xa8Var.f) {
                final byte b5 = 0;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, ue6.M0(2131746936, null), false, d73Var5).setOnClickListener(new View.OnClickListener(sa8Var) { // from class: oa8
                    public final /* synthetic */ sa8 b;

                    {
                        this.b = sa8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b5;
                        ohb ohbVar2 = ohbVar;
                        sa8 sa8Var2 = this.b;
                        switch (b6) {
                            case 0:
                                sa8 sa8Var3 = sa8Var2.x.j1;
                                if (sa8Var3 != null) {
                                    sa8Var3.a();
                                }
                                ohbVar2.S();
                                break;
                            default:
                                sa8 sa8Var4 = sa8Var2.x.j1;
                                if (sa8Var4 != null) {
                                    sa8Var4.a();
                                }
                                ohbVar2.S();
                                break;
                        }
                    }
                });
            }
            if (xa8Var.f && (ya8Var.r1 == dgc.h(ya8Var.s2).e() || ae2.w(14, fg7.s1(ya8Var.s2).M0(Long.valueOf(-ya8Var.r1))) || ((cd6Var = ohbVar.B0) != null && xa8Var.i(cd6Var.j()) && (groupCall = ohbVar.B0.s) != null && groupCall.creator))) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_settings_old, ue6.M0(2131748533, null), false, d73Var5).setOnClickListener(new pa8(sa8Var, d73Var5, ohbVar, (byte) 0));
            }
            if (xa8Var.f) {
                a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_remove, ue6.M0(2131748563, null), false, d73Var5);
                int i7 = etb.q7;
                c4.h(0.12f, i7);
                c4.d(d73Var5.i(i7), d73Var5.i(i7));
                c4.setOnClickListener(new pa8(sa8Var, d73Var5, ohbVar, (byte) 1));
            }
            if (!xa8Var.f) {
                if (!ya8Var.s1) {
                    ebb O1 = fg7.s1(ya8Var.s2).O1();
                    TL_stories.StoryItem storyItem7 = xa8Var.a;
                    int i8 = O1.a;
                    if (storyItem7 != null) {
                        if (storyItem7.dialogId != dgc.h(i8).e()) {
                            if (storyItem7.dialogId > 0) {
                                TLRPC.User X1 = fg7.s1(i8).X1(Long.valueOf(storyItem7.dialogId));
                                if (X1 != null) {
                                    if (X1.bot) {
                                    }
                                }
                            }
                            if (storyItem7.dialogId < 0) {
                                TLRPC.Chat M04 = fg7.s1(i8).M0(Long.valueOf(-storyItem7.dialogId));
                                if (M04 != null) {
                                    if (!M04.creator) {
                                        boolean z9 = storyItem7.out;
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
                a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, R.drawable.msg_delete, ue6.M0(2131751555, null), false, d73Var5);
                int i9 = etb.q7;
                c5.h(0.12f, i9);
                c5.d(d73Var5.i(i9), d73Var5.i(i9));
                b = 1;
                c5.setOnClickListener(new na8(sa8Var, b));
                r22 = (xa8Var != null || (storyItem3 = xa8Var.a) == null || (messageMedia = storyItem3.media) == null || (!z77.V2(messageMedia.document) && ((photo = xa8Var.a.media.photo) == null || !photo.has_stickers))) ? 0 : b;
                if (xa8Var == null) {
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList4 = new ArrayList();
                    TL_stories.StoryItem storyItem8 = xa8Var.a;
                    if (storyItem8 != null && storyItem8.media_areas != null) {
                        for (int i10 = 0; i10 < xa8Var.a.media_areas.size(); i10++) {
                            TL_stories.MediaArea mediaArea2 = xa8Var.a.media_areas.get(i10);
                            if (mediaArea2 instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                                TLRPC.Reaction reaction = mediaArea2.reaction;
                                if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                                    TLRPC.Document e = vl.e(ya8Var.s2, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
                                    if (e != null && (i12 = z77.i1(e)) != null && !hashSet2.contains(Long.valueOf(i12.id))) {
                                        hashSet2.add(Long.valueOf(i12.id));
                                        arrayList4.add(i12);
                                    }
                                }
                            }
                        }
                    }
                    TL_stories.StoryItem storyItem9 = xa8Var.a;
                    if (storyItem9 == null || (arrayList3 = storyItem9.entities) == null || arrayList3.isEmpty()) {
                        dbb dbbVar = xa8Var.b;
                        if (dbbVar != null && (ddbVar = dbbVar.c) != null) {
                            if (ddbVar.T0 != null) {
                                for (int i11 = 0; i11 < xa8Var.b.c.T0.size(); i11++) {
                                    tjc tjcVar = (tjc) xa8Var.b.c.T0.get(i11);
                                    if (tjcVar.a == 4 && (mediaArea = tjcVar.N) != null) {
                                        TLRPC.Reaction reaction2 = mediaArea.reaction;
                                        if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                            TLRPC.Document e2 = vl.e(ya8Var.s2, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id);
                                            if (e2 != null && (i1 = z77.i1(e2)) != null && !hashSet2.contains(Long.valueOf(i1.id))) {
                                                hashSet2.add(Long.valueOf(i1.id));
                                                arrayList4.add(i1);
                                            }
                                        }
                                    }
                                }
                            }
                            CharSequence charSequence = xa8Var.b.c.C0;
                            if ((charSequence instanceof Spanned) && (gmVarArr = (gm[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), gm.class)) != null) {
                                int i13 = 0;
                                while (i13 < gmVarArr.length) {
                                    gm gmVar = gmVarArr[i13];
                                    TLRPC.Document document = gmVar.document;
                                    if (document == null) {
                                        d73Var7 = d73Var5;
                                        document = vl.e(ya8Var.s2, gmVar.documentId);
                                    } else {
                                        d73Var7 = d73Var5;
                                    }
                                    if (document == null) {
                                        context2 = context3;
                                    } else {
                                        TLRPC.InputStickerSet i14 = z77.i1(document);
                                        context2 = context3;
                                        if (!hashSet2.contains(Long.valueOf(i14.id))) {
                                            hashSet2.add(Long.valueOf(i14.id));
                                            arrayList4.add(i14);
                                        }
                                    }
                                    i13++;
                                    context3 = context2;
                                    d73Var5 = d73Var7;
                                }
                            }
                        }
                    } else {
                        for (int i15 = 0; i15 < xa8Var.a.entities.size(); i15++) {
                            TLRPC.MessageEntity messageEntity = xa8Var.a.entities.get(i15);
                            if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                TLRPC.Document document2 = tL_messageEntityCustomEmoji.document;
                                if (document2 == null) {
                                    document2 = vl.e(ya8Var.s2, tL_messageEntityCustomEmoji.document_id);
                                }
                                if (document2 != null) {
                                    TLRPC.InputStickerSet i16 = z77.i1(document2);
                                    if (!hashSet2.contains(Long.valueOf(i16.id))) {
                                        hashSet2.add(Long.valueOf(i16.id));
                                        arrayList4.add(i16);
                                    }
                                }
                            }
                        }
                    }
                    d73Var6 = d73Var5;
                    context = context3;
                    arrayList2 = arrayList4;
                } else {
                    d73Var6 = d73Var5;
                    context = context3;
                    arrayList2 = arrayList;
                }
                boolean z10 = arrayList2 == null && !arrayList2.isEmpty();
                if (r22 == 0 || z10) {
                    d73 d73Var15 = d73Var6;
                    j8 j8Var3 = new j8(etb.H8, d73Var15, context);
                    j8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(j8Var3, vxe.o(-1, 8));
                    TLRPC.MessageMedia messageMedia3 = xa8Var.a.media;
                    tLObject = messageMedia3.document;
                    if (tLObject == null) {
                        tLObject = messageMedia3.photo;
                    }
                    vcb vcbVar = new vcb(sa8Var.r, ya8Var.s2, tLObject, xa8Var.a, r22, arrayList2, d73Var15);
                    vcbVar.setOnClickListener(new wy5(sa8Var, vcbVar, (byte) 19));
                    vcbVar.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(vcbVar, vxe.o(-1, -2));
                }
                return;
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        } else {
            r(actionBarPopupWindow$ActionBarPopupWindowLayout, true);
            final String p = pt7.p(ya8Var.r1, 0L, false);
            boolean d0 = NotificationsCustomSettingsActivity.d0(ya8Var.s2, ya8Var.r1);
            long j2 = ya8Var.r1;
            int i17 = ya8Var.s2;
            if (j2 > 0) {
                ?? X12 = fg7.s1(i17).X1(Long.valueOf(ya8Var.r1));
                chat = X12;
                M03 = null;
                user = X12;
            } else {
                M03 = fg7.s1(i17).M0(Long.valueOf(-ya8Var.r1));
                chat = M03;
                user = null;
            }
            String trim = user == null ? M03 == null ? "" : M03.title : rgc.k(user, true).trim();
            int indexOf = trim.indexOf(" ");
            if (indexOf > 0) {
                trim = trim.substring(0, indexOf);
            }
            final String str5 = trim;
            if (rgc.C(ya8Var.r1) || ya8Var.A0()) {
                b2 = 5;
                d73Var8 = d73Var11;
                sa8Var = this;
            } else {
                if (d0) {
                    chat2 = M03;
                    j = 0;
                    a8 c6 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_mute, ue6.M0(2131747577, null), false, d73Var11);
                    final byte b6 = 0;
                    user2 = user;
                    z = false;
                    final TLRPC.Chat chat3 = chat;
                    View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: qa8
                        public final /* synthetic */ sa8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b7 = b6;
                            String str6 = str5;
                            TLObject tLObject2 = chat3;
                            d73 d73Var16 = d73Var11;
                            String str7 = p;
                            sa8 sa8Var2 = this.b;
                            switch (b7) {
                                case 0:
                                    ya8 ya8Var2 = sa8Var2.x;
                                    fg7.s1(ya8Var2.s2).X3.edit().putBoolean("stories_" + str7, false).apply();
                                    pt7.n(ya8Var2.s2).c0(ya8Var2.r1, 0L, true);
                                    h31 V = new p31(ya8Var2.S0, d73Var16).V(Arrays.asList(tLObject2), gl.T2(ue6.a0("NotificationsStoryMutedHint", null, 2131747576, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    sa8 sa8Var3 = ya8Var2.j1;
                                    if (sa8Var3 != null) {
                                        sa8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    ya8 ya8Var3 = sa8Var2.x;
                                    fg7.s1(ya8Var3.s2).X3.edit().putBoolean("stories_" + str7, true).apply();
                                    pt7.n(ya8Var3.s2).c0(ya8Var3.r1, 0L, true);
                                    h31 V2 = new p31(ya8Var3.S0, d73Var16).V(Arrays.asList(tLObject2), gl.T2(ue6.a0("NotificationsStoryUnmutedHint", null, 2131747573, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    sa8 sa8Var4 = ya8Var3.j1;
                                    if (sa8Var4 != null) {
                                        sa8Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    d73Var8 = d73Var11;
                    c6.setOnClickListener(onClickListener);
                    c6.setMultiline(false);
                } else {
                    chat2 = M03;
                    j = 0;
                    final TLRPC.Chat chat4 = chat;
                    z = false;
                    user2 = user;
                    a8 c7 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unmute, ue6.M0(2131747574, null), false, d73Var11);
                    final byte b7 = 1;
                    View.OnClickListener onClickListener2 = new View.OnClickListener(this) { // from class: qa8
                        public final /* synthetic */ sa8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b72 = b7;
                            String str6 = str5;
                            TLObject tLObject2 = chat4;
                            d73 d73Var16 = d73Var11;
                            String str7 = p;
                            sa8 sa8Var2 = this.b;
                            switch (b72) {
                                case 0:
                                    ya8 ya8Var2 = sa8Var2.x;
                                    fg7.s1(ya8Var2.s2).X3.edit().putBoolean("stories_" + str7, false).apply();
                                    pt7.n(ya8Var2.s2).c0(ya8Var2.r1, 0L, true);
                                    h31 V = new p31(ya8Var2.S0, d73Var16).V(Arrays.asList(tLObject2), gl.T2(ue6.a0("NotificationsStoryMutedHint", null, 2131747576, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    sa8 sa8Var3 = ya8Var2.j1;
                                    if (sa8Var3 != null) {
                                        sa8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    ya8 ya8Var3 = sa8Var2.x;
                                    fg7.s1(ya8Var3.s2).X3.edit().putBoolean("stories_" + str7, true).apply();
                                    pt7.n(ya8Var3.s2).c0(ya8Var3.r1, 0L, true);
                                    h31 V2 = new p31(ya8Var3.S0, d73Var16).V(Arrays.asList(tLObject2), gl.T2(ue6.a0("NotificationsStoryUnmutedHint", null, 2131747573, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    sa8 sa8Var4 = ya8Var3.j1;
                                    if (sa8Var4 != null) {
                                        sa8Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    d73Var8 = d73Var11;
                    c7.setOnClickListener(onClickListener2);
                    c7.setMultiline(false);
                }
                nv6.d0(ya8Var.s2).P0(true);
                boolean z11 = (user2 == null || user2.contact || !nv6.d0(ya8Var.s2).I(ya8Var.r1)) ? z : true;
                if (ya8Var.r1 > j) {
                    z2 = (user2 == null || !user2.contact) ? z : true;
                    if (user2 != null) {
                    }
                    z3 = z;
                } else {
                    TLRPC.Chat chat5 = chat2;
                    z2 = (chat5 == null || ae2.r0(chat5)) ? z : true;
                    if (chat5 != null) {
                    }
                    z3 = z;
                }
                if (z11) {
                    sa8Var = this;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, ue6.M0(2131744392, null), false, d73Var8).setOnClickListener(new na8(sa8Var, (byte) 3));
                } else {
                    sa8Var = this;
                    if (z2) {
                        if (z3) {
                            b2 = 5;
                            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unarchive, ue6.M0(2131743556, null), false, d73Var8).setOnClickListener(new na8(sa8Var, b2));
                        } else {
                            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_archive, ue6.M0(2131754138, null), false, d73Var8).setOnClickListener(new na8(sa8Var, (byte) 4));
                        }
                    }
                }
                b2 = 5;
            }
            if (xa8Var2.f) {
                d73Var9 = d73Var8;
                final byte b8 = 1;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, ue6.M0(2131746936, null), false, d73Var8).setOnClickListener(new View.OnClickListener(sa8Var) { // from class: oa8
                    public final /* synthetic */ sa8 b;

                    {
                        this.b = sa8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b62 = b8;
                        ohb ohbVar2 = ohbVar;
                        sa8 sa8Var2 = this.b;
                        switch (b62) {
                            case 0:
                                sa8 sa8Var3 = sa8Var2.x.j1;
                                if (sa8Var3 != null) {
                                    sa8Var3.a();
                                }
                                ohbVar2.S();
                                break;
                            default:
                                sa8 sa8Var4 = sa8Var2.x.j1;
                                if (sa8Var4 != null) {
                                    sa8Var4.a();
                                }
                                ohbVar2.S();
                                break;
                        }
                    }
                });
            } else {
                d73Var9 = d73Var8;
            }
            if (fg7.s1(ya8Var.s2).M3() || !xa8Var2.e) {
                i4 = R.drawable.msg_gallery_locked2;
            } else {
                boolean z12 = fg7.s1(ya8Var.s2).R3;
                int i18 = 2131744150;
                if (dgc.h(ya8Var.s2).p()) {
                    if (z12) {
                        i5 = R.drawable.menu_quality_sd;
                        i18 = 2131744153;
                    } else {
                        i5 = R.drawable.menu_quality_hd;
                    }
                    String M05 = ue6.M0(i18, null);
                    i4 = R.drawable.msg_gallery_locked2;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, M05, false, d73Var10).setOnClickListener(new v6(b2, ya8Var, z12));
                } else {
                    i4 = R.drawable.msg_gallery_locked2;
                    Drawable drawable = ya8Var.getContext().getDrawable(i4);
                    drawable.setColorFilter(new PorterDuffColorFilter(yn2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                    m98 m98Var = new m98(ya8Var.getContext().getDrawable(R.drawable.menu_quality_hd2), drawable, (byte) 1);
                    int M = gl.M(24.0f);
                    int M2 = gl.M(24.0f);
                    m98Var.e = M;
                    m98Var.f = M2;
                    int M3 = gl.M(1.0f);
                    int i19 = -gl.M(2.0f);
                    m98Var.s = M3;
                    m98Var.w = i19;
                    a8 c8 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_quality_hd, ue6.M0(2131744150, null), false, d73Var10);
                    c8.setOnClickListener(new f98(ya8Var, (byte) 11));
                    c8.setIcon(m98Var);
                }
            }
            if (ya8Var.S2 || !ya8Var.I2 || xa8Var2.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                d73Var5 = d73Var9;
            } else {
                if (dgc.h(ya8Var.s2).p()) {
                    d73Var5 = d73Var9;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_gallery, ue6.M0(2131745644, null), false, d73Var5).setOnClickListener(new na8(sa8Var, (byte) 6));
                } else {
                    d73Var5 = d73Var9;
                    if (!fg7.s1(ya8Var.s2).M3()) {
                        Drawable drawable2 = context3.getDrawable(i4);
                        drawable2.setColorFilter(new PorterDuffColorFilter(yn2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        m98 m98Var2 = new m98(context3.getDrawable(R.drawable.msg_gallery_locked1), drawable2, (byte) 2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        a8 c9 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_gallery, ue6.M0(2131745644, null), false, d73Var5);
                        c9.setIcon(m98Var2);
                        c9.setOnClickListener(new zy4(sa8Var, c9, ohbVar, (byte) 14));
                    }
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (!fg7.s1(ya8Var.s2).M3() && !ya8Var.t1) {
                ya8Var.s0(actionBarPopupWindow$ActionBarPopupWindowLayout7);
            }
            if (ya8Var.K2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_link2, ue6.M0(2131751719, null), false, d73Var5).setOnClickListener(new na8(sa8Var, (byte) 7));
            }
            if (ya8Var.K2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, ue6.M0(2131752955, null), false, d73Var5).setOnClickListener(new na8(sa8Var, (byte) 8));
            }
            TL_stories.StoryItem storyItem10 = xa8Var2.a;
            if (storyItem10 != null) {
                if (storyItem10.translated && TextUtils.equals(storyItem10.translatedLng, w8c.B0())) {
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_translate, ue6.M0(2131749050, null), false, d73Var5).setOnClickListener(new na8(sa8Var, (byte) 9));
                } else {
                    gac gacVar = fg7.s1(ya8Var.s2).j4;
                    TL_stories.StoryItem storyItem11 = xa8Var2.a;
                    gacVar.getClass();
                    if (storyItem11 != null && !TextUtils.isEmpty(storyItem11.caption) && !yw3.d(storyItem11.caption) && ((storyItem11.detectedLng == null && storyItem11.translatedText != null && TextUtils.equals(storyItem11.translatedLng, w8c.B0())) || ((str4 = storyItem11.detectedLng) != null && !gacVar.v(str4)))) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_translate, ue6.M0(2131743598, null), false, d73Var5).setOnClickListener(new na8(sa8Var, (byte) 10));
                        sa8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, xa8Var2.a);
                        if (!ya8Var.S2 && !rgc.C(ya8Var.r1) && !ya8Var.A0()) {
                            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, ue6.M0(2131745944, null), false, d73Var5).setOnClickListener(new pa8(sa8Var, ohbVar, d73Var5));
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        xa8Var = xa8Var2;
                    }
                }
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            sa8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, xa8Var2.a);
            if (!ya8Var.S2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, ue6.M0(2131745944, null), false, d73Var5).setOnClickListener(new pa8(sa8Var, ohbVar, d73Var5));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            xa8Var = xa8Var2;
        }
        b = 1;
        arrayList = null;
        if (xa8Var != null) {
        }
        if (xa8Var == null) {
        }
        if (arrayList2 == null) {
        }
        if (r22 == 0) {
        }
        d73 d73Var152 = d73Var6;
        j8 j8Var32 = new j8(etb.H8, d73Var152, context);
        j8Var32.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(j8Var32, vxe.o(-1, 8));
        TLRPC.MessageMedia messageMedia32 = xa8Var.a.media;
        tLObject = messageMedia32.document;
        if (tLObject == null) {
        }
        vcb vcbVar2 = new vcb(sa8Var.r, ya8Var.s2, tLObject, xa8Var.a, r22, arrayList2, d73Var152);
        vcbVar2.setOnClickListener(new wy5(sa8Var, vcbVar2, (byte) 19));
        vcbVar2.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(vcbVar2, vxe.o(-1, -2));
    }

    @Override // f9
    public final void k() {
        if (!this.c && !this.w[0]) {
            gl.d3(new ia8(this, (byte) 3));
        }
        ya8 ya8Var = this.x;
        ya8Var.j1 = null;
        ya8Var.i1 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        xa8 xa8Var;
        boolean z2 = this.f;
        ya8 ya8Var = this.x;
        if (!z2 || ((xa8Var = ya8Var.E1) != null && xa8Var.b != null)) {
            ya8Var.s3 = null;
            ya8Var.t3 = null;
            return;
        }
        Context context = ya8Var.getContext();
        xn8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
        final byte b = 0;
        final zo4 zo4Var = new zo4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 17);
        u07 u07Var = new u07((byte) 22);
        a8[] a8VarArr = new a8[5];
        u07Var.d = a8VarArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
        u07Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, ue6.M0(2131753741, null), false, null);
        c.setOnClickListener(new h70(swipeBack, (byte) 3));
        c.d(-328966, -328966);
        c.setSelectorColor(268435455);
        View b6Var = new b6(context, (byte) 8);
        b6Var.setMinimumWidth(gl.M(196.0f));
        b6Var.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
        if (ue6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = gl.M(8.0f);
        b6Var.setLayoutParams(layoutParams);
        v7 v7Var = new v7(context, null);
        u07Var.c = v7Var;
        v7Var.setMinimumWidth(gl.M(196.0f));
        v7Var.setDrawShadow(false);
        v7Var.setBackgroundColor(-14540254);
        v7Var.setTextColor(-1);
        v7Var.setOnValueChange(new o92(zo4Var, (byte) 6));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(v7Var, vxe.o(-1, 44));
        View b6Var2 = new b6(context, (byte) 9);
        b6Var2.setMinimumWidth(gl.M(196.0f));
        b6Var2.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
        if (ue6.a0) {
            layoutParams2.gravity = 5;
        }
        layoutParams2.width = -1;
        layoutParams2.height = gl.M(8.0f);
        b6Var2.setLayoutParams(layoutParams2);
        final byte b2 = 3;
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_0_2, ue6.M0(2131744907, null), false, null);
        c2.d(-328966, -328966);
        c2.setOnClickListener(new View.OnClickListener() { // from class: hi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                zo4 zo4Var2 = zo4Var;
                switch (b3) {
                    case 0:
                        zo4Var2.c0(true, true, 0.2f);
                        break;
                    case 1:
                        zo4Var2.c0(true, true, 0.5f);
                        break;
                    case 2:
                        zo4Var2.c0(true, true, 1.0f);
                        break;
                    case 3:
                        zo4Var2.c0(true, true, 1.5f);
                        break;
                    default:
                        zo4Var2.c0(true, true, 2.0f);
                        break;
                }
            }
        });
        c2.setSelectorColor(268435455);
        a8VarArr[0] = c2;
        a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_slow, ue6.M0(2131744910, null), false, null);
        c3.d(-328966, -328966);
        final byte b3 = 1;
        c3.setOnClickListener(new View.OnClickListener() { // from class: hi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                zo4 zo4Var2 = zo4Var;
                switch (b32) {
                    case 0:
                        zo4Var2.c0(true, true, 0.2f);
                        break;
                    case 1:
                        zo4Var2.c0(true, true, 0.5f);
                        break;
                    case 2:
                        zo4Var2.c0(true, true, 1.0f);
                        break;
                    case 3:
                        zo4Var2.c0(true, true, 1.5f);
                        break;
                    default:
                        zo4Var2.c0(true, true, 2.0f);
                        break;
                }
            }
        });
        c3.setSelectorColor(268435455);
        a8VarArr[1] = c3;
        a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_normal, ue6.M0(2131744911, null), false, null);
        c4.d(-328966, -328966);
        final byte b4 = 2;
        c4.setOnClickListener(new View.OnClickListener() { // from class: hi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                zo4 zo4Var2 = zo4Var;
                switch (b32) {
                    case 0:
                        zo4Var2.c0(true, true, 0.2f);
                        break;
                    case 1:
                        zo4Var2.c0(true, true, 0.5f);
                        break;
                    case 2:
                        zo4Var2.c0(true, true, 1.0f);
                        break;
                    case 3:
                        zo4Var2.c0(true, true, 1.5f);
                        break;
                    default:
                        zo4Var2.c0(true, true, 2.0f);
                        break;
                }
            }
        });
        c4.setSelectorColor(268435455);
        a8VarArr[2] = c4;
        a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_fast, ue6.M0(2131744914, null), false, null);
        c5.d(-328966, -328966);
        c5.setOnClickListener(new View.OnClickListener() { // from class: hi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                zo4 zo4Var2 = zo4Var;
                switch (b32) {
                    case 0:
                        zo4Var2.c0(true, true, 0.2f);
                        break;
                    case 1:
                        zo4Var2.c0(true, true, 0.5f);
                        break;
                    case 2:
                        zo4Var2.c0(true, true, 1.0f);
                        break;
                    case 3:
                        zo4Var2.c0(true, true, 1.5f);
                        break;
                    default:
                        zo4Var2.c0(true, true, 2.0f);
                        break;
                }
            }
        });
        c5.setSelectorColor(268435455);
        a8VarArr[3] = c5;
        a8 c6 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_superfast, ue6.M0(2131744908, null), false, null);
        c6.d(-328966, -328966);
        final byte b5 = 4;
        c6.setOnClickListener(new View.OnClickListener() { // from class: hi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                zo4 zo4Var2 = zo4Var;
                switch (b32) {
                    case 0:
                        zo4Var2.c0(true, true, 0.2f);
                        break;
                    case 1:
                        zo4Var2.c0(true, true, 0.5f);
                        break;
                    case 2:
                        zo4Var2.c0(true, true, 1.0f);
                        break;
                    case 3:
                        zo4Var2.c0(true, true, 1.5f);
                        break;
                    default:
                        zo4Var2.c0(true, true, 2.0f);
                        break;
                }
            }
        });
        c6.setSelectorColor(268435455);
        a8VarArr[4] = c6;
        ya8Var.s3 = u07Var;
        u07Var.E0(true, ohb.B1);
        Context context2 = ya8Var.getContext();
        d73 d73Var = this.d;
        a8 a8Var = new a8(0, d73Var, context2, false, false);
        ya8Var.t3 = a8Var;
        a8Var.j(ue6.M0(2131744915, null), R.drawable.msg_speed, null);
        ya8Var.g1(true);
        ya8Var.t3.setMinimumWidth(gl.M(196.0f));
        ya8Var.t3.setRightIcon(R.drawable.msg_arrowright);
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(ya8Var.t3);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ya8Var.t3.getLayoutParams();
        if (ue6.a0) {
            layoutParams3.gravity = 5;
        }
        layoutParams3.width = -1;
        layoutParams3.height = gl.M(48.0f);
        ya8Var.t3.setLayoutParams(layoutParams3);
        int b6 = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) ya8Var.s3.b);
        a8 a8Var2 = ya8Var.t3;
        a8Var2.Q = new ma8(actionBarPopupWindow$ActionBarPopupWindowLayout, b6, (byte) 0);
        a8Var2.setOnClickListener(new na8(this, (byte) 2));
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        if (z) {
            j8 j8Var = new j8(etb.H8, d73Var, ya8Var.getContext());
            j8Var.setTag(R.id.fit_width_tag, 1);
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, vxe.o(-1, 8));
        }
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat M0;
        ya8 ya8Var = this.x;
        if (!ya8Var.t1 || storyItem == null || (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) || (M0 = fg7.s1(ya8Var.s2).M0(Long.valueOf(-ya8Var.r1))) == null) {
            return;
        }
        TLRPC.ChatFull N0 = fg7.s1(ya8Var.s2).N0(M0.id);
        if (N0 == null) {
            N0 = vi7.a0(ya8Var.s2).F0(M0.id, true, new CountDownLatch(1), false, false, 0);
        }
        if (N0 == null || !N0.can_view_stats) {
            return;
        }
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stats, ue6.M0(2131743181, null), false, this.d).setOnClickListener(new bg((Object) this, (Object) storyItem, (Object) this.e, (Object) M0, (byte) 13));
    }
}
