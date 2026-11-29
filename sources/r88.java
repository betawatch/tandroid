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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class r88 extends f9 {
    public boolean c;
    public final /* synthetic */ f73 d;
    public final /* synthetic */ lfb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ v88 s;
    public final /* synthetic */ boolean[] w;
    public final /* synthetic */ x88 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r88(x88 x88Var, Context context, f73 f73Var, f73 f73Var2, lfb lfbVar, boolean z, boolean z2, boolean z3, Context context2, v88 v88Var, boolean[] zArr) {
        super(context, f73Var, true);
        this.x = x88Var;
        this.d = f73Var2;
        this.e = lfbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = v88Var;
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
    /* JADX WARN: Code restructure failed: missing block: B:411:0x08fe, code lost:
    
        if (r2.bot_can_edit != false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x0929, code lost:
    
        if (r2.delete_stories != false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:430:0x0933, code lost:
    
        if (r0.delete_stories != false) goto L342;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x098c  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0b3a  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0b01  */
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
        f73 f73Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        TL_stories.StoryItem storyItem2;
        w88 w88Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3;
        f73 f73Var2;
        f73 f73Var3;
        String M0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4;
        final r88 r88Var;
        f73 f73Var4;
        String str;
        int i;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5;
        f73 f73Var5;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6;
        ArrayList arrayList;
        byte b;
        wb6 wb6Var;
        TLRPC.GroupCall groupCall;
        wb6 wb6Var2;
        String str2;
        String M02;
        int i2;
        String str3;
        int i3;
        ?? r22;
        f73 f73Var6;
        Context context;
        ArrayList arrayList2;
        TLObject tLObject;
        zab zabVar;
        hn[] hnVarArr;
        f73 f73Var7;
        Context context2;
        TL_stories.MediaArea mediaArea;
        TLRPC.InputStickerSet i1;
        ArrayList<TLRPC.MessageEntity> arrayList3;
        TLRPC.InputStickerSet i12;
        TL_stories.StoryItem storyItem3;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        TLRPC.Chat N0;
        TLRPC.Chat chat;
        TLRPC.User user;
        byte b2;
        f73 f73Var8;
        f73 f73Var9;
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
        x88 x88Var = this.x;
        f73 f73Var10 = x88Var.r0;
        w88 w88Var2 = x88Var.E1;
        boolean z4 = this.h;
        Context context3 = this.r;
        final lfb lfbVar = this.e;
        final f73 f73Var11 = this.d;
        if (z4 || w88Var2.b != null) {
            TL_stories.StoryItem storyItem4 = w88Var2.a;
            if (w88Var2.b != null) {
                storyItem = storyItem4;
                f73Var = f73Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_cancel, nd6.M0(2131752538, null), false, f73Var11).setOnClickListener(new m88(this, (byte) 0));
            } else {
                storyItem = storyItem4;
                f73Var = f73Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (storyItem == null) {
                return;
            }
            if (!(x88Var.s1 || x88Var.I1.g(x88Var.r1)) || w88Var2.f || (storyItem2 = w88Var2.a) == null) {
                w88Var = w88Var2;
            } else {
                HashSet hashSet = storyItem2.albums != null ? new HashSet(storyItem2.albums) : new HashSet();
                bw5 bw5Var = new bw5(actionBarPopupWindow$ActionBarPopupWindowLayout2, f73Var);
                bw5Var.b(R.drawable.ic_ab_back, nd6.M0(2131753717, null), new lx2(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 1), false);
                bw5Var.j();
                w88Var = w88Var2;
                o8b A = x88Var.getStoriesController().A(x88Var.r1, true);
                o8b A2 = x88Var.I1.A(x88Var.r1, false);
                boolean z5 = A2 != null && A2.a();
                kf7 kf7Var = new kf7((Object) this, (Object) f73Var, (Object) storyItem2, (byte) 26);
                f73 f73Var12 = f73Var;
                f73Var = f73Var12;
                bw5.e(bw5Var, A, hashSet, z5, kf7Var, new kv0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) f73Var12, (byte) 15));
                int b3 = actionBarPopupWindow$ActionBarPopupWindowLayout2.b(bw5Var.B);
                a8 a8Var = new a8(0, f73Var, x88Var.getContext(), false, false);
                x88Var.u3 = a8Var;
                a8Var.j(nd6.M0(2131744430, null), R.drawable.menu_album_add, null);
                a8 a8Var2 = x88Var.u3;
                a8Var2.Q = new l88(actionBarPopupWindow$ActionBarPopupWindowLayout2, b3, (byte) 1);
                a8Var2.setOnClickListener(new m88(this, (byte) 15));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(x88Var.u3);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.c = true;
                j8 j8Var = new j8(brb.H8, f73Var, x88Var.getContext());
                j8Var.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(j8Var, dve.o(-1, 8));
            }
            byte b4 = 13;
            if (x88Var.s1) {
                boolean isEmpty = storyItem.privacy.isEmpty();
                int i6 = x88Var.s2;
                ucb ucbVar = isEmpty ? new ucb(3, i6, new ArrayList()) : new ucb(i6, storyItem.privacy);
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                f73Var2 = f73Var;
                a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_view_file, nd6.M0(2131742477, null), false, f73Var2);
                c.setSubtext(ucbVar.toString());
                c.setOnClickListener(new ey4(this, ucbVar, storyItem, b4));
                c.setItemHeight(56);
            } else {
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                f73Var2 = f73Var;
            }
            r(actionBarPopupWindow$ActionBarPopupWindowLayout3, false);
            if (x88Var.s1 || this.f) {
                j8 j8Var2 = new j8(brb.H8, f73Var2, x88Var.getContext());
                j8Var2.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout3.a(j8Var2, dve.o(-1, 8));
            }
            if (!x88Var.S2 && !w88Var.f && ((x88Var.A0() || ye7.t1(x88Var.s2).l5()) && this.n)) {
                a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_edit, nd6.M0(x88Var.A0() ? 2131751221 : 2131751153, null), false, f73Var2);
                x88Var.i1 = c2;
                f73 f73Var13 = f73Var2;
                f73Var2 = f73Var13;
                c2.setOnClickListener(new ni(this, f73Var13, this.r, lfbVar, this.s, (byte) 12));
                if (x88Var.I1.L(x88Var.r1) && w88Var.e && !rha.b()) {
                    x88Var.i1.setAlpha(0.5f);
                }
            }
            TL_stories.StoryItem storyItem5 = w88Var.a;
            if (storyItem5 == null || !w88Var.e || w88Var.f || !(storyItem5.pinned || x88Var.B0())) {
                f73Var3 = f73Var2;
            } else {
                f73Var3 = f73Var2;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_cover_stories, nd6.M0(2131744296, null), false, f73Var2).setOnClickListener(new ni(this, this.r, storyItem, lfbVar, this.s, (byte) 13));
            }
            if ((x88Var.s1 || (x88Var.t1 && ye7.t1(x88Var.s2).P1().g(storyItem.dialogId))) && !w88Var.f) {
                boolean z6 = storyItem.pinned;
                boolean z7 = !z6;
                if (x88Var.s1) {
                    if (z6) {
                        str = null;
                        i = 2131754098;
                    } else {
                        i = 2131745605;
                        str = null;
                    }
                    M0 = nd6.M0(i, str);
                } else {
                    M0 = nd6.M0(!z6 ? 2131745606 : 2131746007, null);
                }
                f73 f73Var14 = f73Var3;
                a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !z6 ? R.drawable.msg_save_story : R.drawable.menu_unsave_story, M0, false, f73Var14);
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                m83 m83Var = new m83(this, storyItem, z7, f73Var14, (byte) 4);
                r88Var = this;
                f73Var4 = f73Var14;
                c3.setOnClickListener(m83Var);
            } else {
                r88Var = this;
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                f73Var4 = f73Var3;
            }
            r88Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout4, storyItem);
            if (x88Var.S2 || w88Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                f73Var5 = f73Var4;
            } else {
                if (w88Var.e) {
                    i3 = 2131745604;
                    str3 = null;
                } else {
                    str3 = null;
                    i3 = 2131745635;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                f73Var5 = f73Var4;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_gallery, nd6.M0(i3, str3), false, f73Var5).setOnClickListener(new m88(r88Var, (byte) 11));
            }
            if (!ye7.t1(x88Var.s2).N3() && !w88Var.f && !x88Var.t1) {
                x88Var.s0(actionBarPopupWindow$ActionBarPopupWindowLayout5);
            }
            if (x88Var.t1 && x88Var.K2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_link, nd6.M0(2131751695, null), false, f73Var5).setOnClickListener(new m88(r88Var, (byte) 12));
            }
            if (x88Var.K2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, nd6.M0(2131752931, null), false, f73Var5).setOnClickListener(new m88(r88Var, b4));
            }
            TL_stories.StoryItem storyItem6 = w88Var.a;
            if (storyItem6 != null) {
                TLRPC.MessageMedia messageMedia2 = storyItem6.media;
                if ((messageMedia2 instanceof TLRPC.TL_messageMediaVideoStream) && (wb6Var2 = wb6.N) != null && wb6Var2.i(((TLRPC.TL_messageMediaVideoStream) messageMedia2).call)) {
                    wb6 wb6Var3 = wb6.N;
                    boolean z8 = wb6Var3 != null && wb6Var3.r();
                    if (z8) {
                        str2 = null;
                        M02 = nd6.M0(2131743472, null);
                        i2 = R.drawable.msg_voice_unmuted;
                    } else {
                        str2 = null;
                        M02 = nd6.M0(2131748036, null);
                        i2 = R.drawable.msg_voice_muted;
                    }
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i2, M02, false, f73Var5).setOnClickListener(new v6((byte) 6, r88Var, z8));
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_camera_retake, nd6.M0(2131754747, str2), false, f73Var5).setOnClickListener(new m88(r88Var, (byte) 14));
                }
            }
            if (w88Var.f) {
                final byte b5 = 0;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, nd6.M0(2131746917, null), false, f73Var5).setOnClickListener(new View.OnClickListener(r88Var) { // from class: n88
                    public final /* synthetic */ r88 b;

                    {
                        this.b = r88Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b5;
                        lfb lfbVar2 = lfbVar;
                        r88 r88Var2 = this.b;
                        switch (b6) {
                            case 0:
                                r88 r88Var3 = r88Var2.x.j1;
                                if (r88Var3 != null) {
                                    r88Var3.a();
                                }
                                lfbVar2.S();
                                break;
                            default:
                                r88 r88Var4 = r88Var2.x.j1;
                                if (r88Var4 != null) {
                                    r88Var4.a();
                                }
                                lfbVar2.S();
                                break;
                        }
                    }
                });
            }
            if (w88Var.f && (x88Var.r1 == aec.h(x88Var.s2).e() || de2.w(14, ye7.t1(x88Var.s2).N0(Long.valueOf(-x88Var.r1))) || ((wb6Var = lfbVar.B0) != null && w88Var.i(wb6Var.j()) && (groupCall = lfbVar.B0.s) != null && groupCall.creator))) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_settings_old, nd6.M0(2131748512, null), false, f73Var5).setOnClickListener(new o88(r88Var, f73Var5, lfbVar, (byte) 0));
            }
            if (w88Var.f) {
                a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_remove, nd6.M0(2131748542, null), false, f73Var5);
                int i7 = brb.q7;
                c4.h(0.12f, i7);
                c4.d(f73Var5.h(i7), f73Var5.h(i7));
                c4.setOnClickListener(new o88(r88Var, f73Var5, lfbVar, (byte) 1));
            }
            if (!w88Var.f) {
                if (!x88Var.s1) {
                    z8b P1 = ye7.t1(x88Var.s2).P1();
                    TL_stories.StoryItem storyItem7 = w88Var.a;
                    int i8 = P1.a;
                    if (storyItem7 != null) {
                        if (storyItem7.dialogId != aec.h(i8).e()) {
                            if (storyItem7.dialogId > 0) {
                                TLRPC.User Y1 = ye7.t1(i8).Y1(Long.valueOf(storyItem7.dialogId));
                                if (Y1 != null) {
                                    if (Y1.bot) {
                                    }
                                }
                            }
                            if (storyItem7.dialogId < 0) {
                                TLRPC.Chat N02 = ye7.t1(i8).N0(Long.valueOf(-storyItem7.dialogId));
                                if (N02 != null) {
                                    if (!N02.creator) {
                                        boolean z9 = storyItem7.out;
                                        if (z9) {
                                            TLRPC.TL_chatAdminRights tL_chatAdminRights = N02.admin_rights;
                                            if (tL_chatAdminRights != null) {
                                                if (!tL_chatAdminRights.post_stories) {
                                                }
                                            }
                                        }
                                        if (!z9) {
                                            TLRPC.TL_chatAdminRights tL_chatAdminRights2 = N02.admin_rights;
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
                a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, R.drawable.msg_delete, nd6.M0(2131751531, null), false, f73Var5);
                int i9 = brb.q7;
                c5.h(0.12f, i9);
                c5.d(f73Var5.h(i9), f73Var5.h(i9));
                b = 1;
                c5.setOnClickListener(new m88(r88Var, b));
                r22 = (w88Var != null || (storyItem3 = w88Var.a) == null || (messageMedia = storyItem3.media) == null || (!s67.V2(messageMedia.document) && ((photo = w88Var.a.media.photo) == null || !photo.has_stickers))) ? 0 : b;
                if (w88Var == null) {
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList4 = new ArrayList();
                    TL_stories.StoryItem storyItem8 = w88Var.a;
                    if (storyItem8 != null && storyItem8.media_areas != null) {
                        for (int i10 = 0; i10 < w88Var.a.media_areas.size(); i10++) {
                            TL_stories.MediaArea mediaArea2 = w88Var.a.media_areas.get(i10);
                            if (mediaArea2 instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                                TLRPC.Reaction reaction = mediaArea2.reaction;
                                if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                                    TLRPC.Document e = wm.e(x88Var.s2, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
                                    if (e != null && (i12 = s67.i1(e)) != null && !hashSet2.contains(Long.valueOf(i12.id))) {
                                        hashSet2.add(Long.valueOf(i12.id));
                                        arrayList4.add(i12);
                                    }
                                }
                            }
                        }
                    }
                    TL_stories.StoryItem storyItem9 = w88Var.a;
                    if (storyItem9 == null || (arrayList3 = storyItem9.entities) == null || arrayList3.isEmpty()) {
                        y8b y8bVar = w88Var.b;
                        if (y8bVar != null && (zabVar = y8bVar.c) != null) {
                            if (zabVar.T0 != null) {
                                for (int i11 = 0; i11 < w88Var.b.c.T0.size(); i11++) {
                                    ohc ohcVar = (ohc) w88Var.b.c.T0.get(i11);
                                    if (ohcVar.a == 4 && (mediaArea = ohcVar.N) != null) {
                                        TLRPC.Reaction reaction2 = mediaArea.reaction;
                                        if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                            TLRPC.Document e2 = wm.e(x88Var.s2, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id);
                                            if (e2 != null && (i1 = s67.i1(e2)) != null && !hashSet2.contains(Long.valueOf(i1.id))) {
                                                hashSet2.add(Long.valueOf(i1.id));
                                                arrayList4.add(i1);
                                            }
                                        }
                                    }
                                }
                            }
                            CharSequence charSequence = w88Var.b.c.C0;
                            if ((charSequence instanceof Spanned) && (hnVarArr = (hn[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), hn.class)) != null) {
                                int i13 = 0;
                                while (i13 < hnVarArr.length) {
                                    hn hnVar = hnVarArr[i13];
                                    TLRPC.Document document = hnVar.document;
                                    if (document == null) {
                                        f73Var7 = f73Var5;
                                        document = wm.e(x88Var.s2, hnVar.documentId);
                                    } else {
                                        f73Var7 = f73Var5;
                                    }
                                    if (document == null) {
                                        context2 = context3;
                                    } else {
                                        TLRPC.InputStickerSet i14 = s67.i1(document);
                                        context2 = context3;
                                        if (!hashSet2.contains(Long.valueOf(i14.id))) {
                                            hashSet2.add(Long.valueOf(i14.id));
                                            arrayList4.add(i14);
                                        }
                                    }
                                    i13++;
                                    context3 = context2;
                                    f73Var5 = f73Var7;
                                }
                            }
                        }
                    } else {
                        for (int i15 = 0; i15 < w88Var.a.entities.size(); i15++) {
                            TLRPC.MessageEntity messageEntity = w88Var.a.entities.get(i15);
                            if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                TLRPC.Document document2 = tL_messageEntityCustomEmoji.document;
                                if (document2 == null) {
                                    document2 = wm.e(x88Var.s2, tL_messageEntityCustomEmoji.document_id);
                                }
                                if (document2 != null) {
                                    TLRPC.InputStickerSet i16 = s67.i1(document2);
                                    if (!hashSet2.contains(Long.valueOf(i16.id))) {
                                        hashSet2.add(Long.valueOf(i16.id));
                                        arrayList4.add(i16);
                                    }
                                }
                            }
                        }
                    }
                    f73Var6 = f73Var5;
                    context = context3;
                    arrayList2 = arrayList4;
                } else {
                    f73Var6 = f73Var5;
                    context = context3;
                    arrayList2 = arrayList;
                }
                boolean z10 = arrayList2 == null && !arrayList2.isEmpty();
                if (r22 == 0 || z10) {
                    f73 f73Var15 = f73Var6;
                    j8 j8Var3 = new j8(brb.H8, f73Var15, context);
                    j8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(j8Var3, dve.o(-1, 8));
                    TLRPC.MessageMedia messageMedia3 = w88Var.a.media;
                    tLObject = messageMedia3.document;
                    if (tLObject == null) {
                        tLObject = messageMedia3.photo;
                    }
                    rab rabVar = new rab(r88Var.r, x88Var.s2, tLObject, w88Var.a, r22, arrayList2, f73Var15);
                    rabVar.setOnClickListener(new qx5(r88Var, rabVar, (byte) 18));
                    rabVar.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(rabVar, dve.o(-1, -2));
                }
                return;
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        } else {
            r(actionBarPopupWindow$ActionBarPopupWindowLayout, true);
            final String p = nr7.p(x88Var.r1, 0L, false);
            boolean d0 = NotificationsCustomSettingsActivity.d0(x88Var.s2, x88Var.r1);
            long j2 = x88Var.r1;
            int i17 = x88Var.s2;
            if (j2 > 0) {
                ?? Y12 = ye7.t1(i17).Y1(Long.valueOf(x88Var.r1));
                chat = Y12;
                N0 = null;
                user = Y12;
            } else {
                N0 = ye7.t1(i17).N0(Long.valueOf(-x88Var.r1));
                chat = N0;
                user = null;
            }
            String trim = user == null ? N0 == null ? "" : N0.title : nec.k(user, true).trim();
            int indexOf = trim.indexOf(" ");
            if (indexOf > 0) {
                trim = trim.substring(0, indexOf);
            }
            final String str5 = trim;
            if (nec.C(x88Var.r1) || x88Var.A0()) {
                b2 = 5;
                f73Var8 = f73Var11;
                r88Var = this;
            } else {
                if (d0) {
                    chat2 = N0;
                    j = 0;
                    a8 c6 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_mute, nd6.M0(2131747558, null), false, f73Var11);
                    final byte b6 = 0;
                    user2 = user;
                    z = false;
                    final TLRPC.Chat chat3 = chat;
                    View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: p88
                        public final /* synthetic */ r88 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b7 = b6;
                            String str6 = str5;
                            TLObject tLObject2 = chat3;
                            f73 f73Var16 = f73Var11;
                            String str7 = p;
                            r88 r88Var2 = this.b;
                            switch (b7) {
                                case 0:
                                    x88 x88Var2 = r88Var2.x;
                                    ye7.t1(x88Var2.s2).X3.edit().putBoolean("stories_" + str7, false).apply();
                                    nr7.n(x88Var2.s2).c0(x88Var2.r1, 0L, true);
                                    v31 V = new d41(x88Var2.S0, f73Var16).V(Arrays.asList(tLObject2), hm.S2(nd6.a0("NotificationsStoryMutedHint", null, 2131747557, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    r88 r88Var3 = x88Var2.j1;
                                    if (r88Var3 != null) {
                                        r88Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    x88 x88Var3 = r88Var2.x;
                                    ye7.t1(x88Var3.s2).X3.edit().putBoolean("stories_" + str7, true).apply();
                                    nr7.n(x88Var3.s2).c0(x88Var3.r1, 0L, true);
                                    v31 V2 = new d41(x88Var3.S0, f73Var16).V(Arrays.asList(tLObject2), hm.S2(nd6.a0("NotificationsStoryUnmutedHint", null, 2131747554, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    r88 r88Var4 = x88Var3.j1;
                                    if (r88Var4 != null) {
                                        r88Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    f73Var8 = f73Var11;
                    c6.setOnClickListener(onClickListener);
                    c6.setMultiline(false);
                } else {
                    chat2 = N0;
                    j = 0;
                    final TLRPC.Chat chat4 = chat;
                    z = false;
                    user2 = user;
                    a8 c7 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unmute, nd6.M0(2131747555, null), false, f73Var11);
                    final byte b7 = 1;
                    View.OnClickListener onClickListener2 = new View.OnClickListener(this) { // from class: p88
                        public final /* synthetic */ r88 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b72 = b7;
                            String str6 = str5;
                            TLObject tLObject2 = chat4;
                            f73 f73Var16 = f73Var11;
                            String str7 = p;
                            r88 r88Var2 = this.b;
                            switch (b72) {
                                case 0:
                                    x88 x88Var2 = r88Var2.x;
                                    ye7.t1(x88Var2.s2).X3.edit().putBoolean("stories_" + str7, false).apply();
                                    nr7.n(x88Var2.s2).c0(x88Var2.r1, 0L, true);
                                    v31 V = new d41(x88Var2.S0, f73Var16).V(Arrays.asList(tLObject2), hm.S2(nd6.a0("NotificationsStoryMutedHint", null, 2131747557, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    r88 r88Var3 = x88Var2.j1;
                                    if (r88Var3 != null) {
                                        r88Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    x88 x88Var3 = r88Var2.x;
                                    ye7.t1(x88Var3.s2).X3.edit().putBoolean("stories_" + str7, true).apply();
                                    nr7.n(x88Var3.s2).c0(x88Var3.r1, 0L, true);
                                    v31 V2 = new d41(x88Var3.S0, f73Var16).V(Arrays.asList(tLObject2), hm.S2(nd6.a0("NotificationsStoryUnmutedHint", null, 2131747554, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    r88 r88Var4 = x88Var3.j1;
                                    if (r88Var4 != null) {
                                        r88Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    f73Var8 = f73Var11;
                    c7.setOnClickListener(onClickListener2);
                    c7.setMultiline(false);
                }
                iu6.d0(x88Var.s2).P0(true);
                boolean z11 = (user2 == null || user2.contact || !iu6.d0(x88Var.s2).I(x88Var.r1)) ? z : true;
                if (x88Var.r1 > j) {
                    z2 = (user2 == null || !user2.contact) ? z : true;
                    if (user2 != null) {
                    }
                    z3 = z;
                } else {
                    TLRPC.Chat chat5 = chat2;
                    z2 = (chat5 == null || de2.r0(chat5)) ? z : true;
                    if (chat5 != null) {
                    }
                    z3 = z;
                }
                if (z11) {
                    r88Var = this;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, nd6.M0(2131744373, null), false, f73Var8).setOnClickListener(new m88(r88Var, (byte) 3));
                } else {
                    r88Var = this;
                    if (z2) {
                        if (z3) {
                            b2 = 5;
                            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unarchive, nd6.M0(2131743537, null), false, f73Var8).setOnClickListener(new m88(r88Var, b2));
                        } else {
                            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_archive, nd6.M0(2131754114, null), false, f73Var8).setOnClickListener(new m88(r88Var, (byte) 4));
                        }
                    }
                }
                b2 = 5;
            }
            if (w88Var2.f) {
                f73Var9 = f73Var8;
                final byte b8 = 1;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, nd6.M0(2131746917, null), false, f73Var8).setOnClickListener(new View.OnClickListener(r88Var) { // from class: n88
                    public final /* synthetic */ r88 b;

                    {
                        this.b = r88Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b62 = b8;
                        lfb lfbVar2 = lfbVar;
                        r88 r88Var2 = this.b;
                        switch (b62) {
                            case 0:
                                r88 r88Var3 = r88Var2.x.j1;
                                if (r88Var3 != null) {
                                    r88Var3.a();
                                }
                                lfbVar2.S();
                                break;
                            default:
                                r88 r88Var4 = r88Var2.x.j1;
                                if (r88Var4 != null) {
                                    r88Var4.a();
                                }
                                lfbVar2.S();
                                break;
                        }
                    }
                });
            } else {
                f73Var9 = f73Var8;
            }
            if (ye7.t1(x88Var.s2).N3() || !w88Var2.e) {
                i4 = R.drawable.msg_gallery_locked2;
            } else {
                boolean z12 = ye7.t1(x88Var.s2).R3;
                int i18 = 2131744131;
                if (aec.h(x88Var.s2).p()) {
                    if (z12) {
                        i5 = R.drawable.menu_quality_sd;
                        i18 = 2131744134;
                    } else {
                        i5 = R.drawable.menu_quality_hd;
                    }
                    String M03 = nd6.M0(i18, null);
                    i4 = R.drawable.msg_gallery_locked2;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, M03, false, f73Var10).setOnClickListener(new v6(b2, x88Var, z12));
                } else {
                    i4 = R.drawable.msg_gallery_locked2;
                    Drawable drawable = x88Var.getContext().getDrawable(i4);
                    drawable.setColorFilter(new PorterDuffColorFilter(co2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                    l78 l78Var = new l78(x88Var.getContext().getDrawable(R.drawable.menu_quality_hd2), drawable, (byte) 1);
                    int L = hm.L(24.0f);
                    int L2 = hm.L(24.0f);
                    l78Var.e = L;
                    l78Var.f = L2;
                    int L3 = hm.L(1.0f);
                    int i19 = -hm.L(2.0f);
                    l78Var.s = L3;
                    l78Var.w = i19;
                    a8 c8 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_quality_hd, nd6.M0(2131744131, null), false, f73Var10);
                    c8.setOnClickListener(new d78(x88Var, (byte) 11));
                    c8.setIcon(l78Var);
                }
            }
            if (x88Var.S2 || !x88Var.I2 || w88Var2.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                f73Var5 = f73Var9;
            } else {
                if (aec.h(x88Var.s2).p()) {
                    f73Var5 = f73Var9;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_gallery, nd6.M0(2131745625, null), false, f73Var5).setOnClickListener(new m88(r88Var, (byte) 6));
                } else {
                    f73Var5 = f73Var9;
                    if (!ye7.t1(x88Var.s2).N3()) {
                        Drawable drawable2 = context3.getDrawable(i4);
                        drawable2.setColorFilter(new PorterDuffColorFilter(co2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        l78 l78Var2 = new l78(context3.getDrawable(R.drawable.msg_gallery_locked1), drawable2, (byte) 2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        a8 c9 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_gallery, nd6.M0(2131745625, null), false, f73Var5);
                        c9.setIcon(l78Var2);
                        c9.setOnClickListener(new ey4(r88Var, c9, lfbVar, (byte) 14));
                    }
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (!ye7.t1(x88Var.s2).N3() && !x88Var.t1) {
                x88Var.s0(actionBarPopupWindow$ActionBarPopupWindowLayout7);
            }
            if (x88Var.K2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_link2, nd6.M0(2131751695, null), false, f73Var5).setOnClickListener(new m88(r88Var, (byte) 7));
            }
            if (x88Var.K2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, nd6.M0(2131752931, null), false, f73Var5).setOnClickListener(new m88(r88Var, (byte) 8));
            }
            TL_stories.StoryItem storyItem10 = w88Var2.a;
            if (storyItem10 != null) {
                if (storyItem10.translated && TextUtils.equals(storyItem10.translatedLng, s6c.H0())) {
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_translate, nd6.M0(2131749026, null), false, f73Var5).setOnClickListener(new m88(r88Var, (byte) 9));
                } else {
                    b8c b8cVar = ye7.t1(x88Var.s2).j4;
                    TL_stories.StoryItem storyItem11 = w88Var2.a;
                    b8cVar.getClass();
                    if (storyItem11 != null && !TextUtils.isEmpty(storyItem11.caption) && !uw3.d(storyItem11.caption) && ((storyItem11.detectedLng == null && storyItem11.translatedText != null && TextUtils.equals(storyItem11.translatedLng, s6c.H0())) || ((str4 = storyItem11.detectedLng) != null && !b8cVar.v(str4)))) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_translate, nd6.M0(2131743579, null), false, f73Var5).setOnClickListener(new m88(r88Var, (byte) 10));
                        r88Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, w88Var2.a);
                        if (!x88Var.S2 && !nec.C(x88Var.r1) && !x88Var.A0()) {
                            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, nd6.M0(2131745925, null), false, f73Var5).setOnClickListener(new o88(r88Var, lfbVar, f73Var5));
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        w88Var = w88Var2;
                    }
                }
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            r88Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, w88Var2.a);
            if (!x88Var.S2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, nd6.M0(2131745925, null), false, f73Var5).setOnClickListener(new o88(r88Var, lfbVar, f73Var5));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            w88Var = w88Var2;
        }
        b = 1;
        arrayList = null;
        if (w88Var != null) {
        }
        if (w88Var == null) {
        }
        if (arrayList2 == null) {
        }
        if (r22 == 0) {
        }
        f73 f73Var152 = f73Var6;
        j8 j8Var32 = new j8(brb.H8, f73Var152, context);
        j8Var32.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(j8Var32, dve.o(-1, 8));
        TLRPC.MessageMedia messageMedia32 = w88Var.a.media;
        tLObject = messageMedia32.document;
        if (tLObject == null) {
        }
        rab rabVar2 = new rab(r88Var.r, x88Var.s2, tLObject, w88Var.a, r22, arrayList2, f73Var152);
        rabVar2.setOnClickListener(new qx5(r88Var, rabVar2, (byte) 18));
        rabVar2.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(rabVar2, dve.o(-1, -2));
    }

    @Override // f9
    public final void k() {
        if (!this.c && !this.w[0]) {
            hm.c3(new i88(this, (byte) 3));
        }
        x88 x88Var = this.x;
        x88Var.j1 = null;
        x88Var.i1 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        w88 w88Var;
        boolean z2 = this.f;
        x88 x88Var = this.x;
        if (!z2 || ((w88Var = x88Var.E1) != null && w88Var.b != null)) {
            x88Var.s3 = null;
            x88Var.t3 = null;
            return;
        }
        Context context = x88Var.getContext();
        rl8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
        final byte b = 0;
        final do4 do4Var = new do4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 17);
        oz6 oz6Var = new oz6((byte) 22);
        a8[] a8VarArr = new a8[5];
        oz6Var.d = a8VarArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
        oz6Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, nd6.M0(2131753717, null), false, null);
        c.setOnClickListener(new x70(swipeBack, (byte) 3));
        c.d(-328966, -328966);
        c.setSelectorColor(268435455);
        View b6Var = new b6(context, (byte) 8);
        b6Var.setMinimumWidth(hm.L(196.0f));
        b6Var.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
        if (nd6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = hm.L(8.0f);
        b6Var.setLayoutParams(layoutParams);
        v7 v7Var = new v7(context, null);
        oz6Var.c = v7Var;
        v7Var.setMinimumWidth(hm.L(196.0f));
        v7Var.setDrawShadow(false);
        v7Var.setBackgroundColor(-14540254);
        v7Var.setTextColor(-1);
        v7Var.setOnValueChange(new q92(do4Var, (byte) 6));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(v7Var, dve.o(-1, 44));
        View b6Var2 = new b6(context, (byte) 9);
        b6Var2.setMinimumWidth(hm.L(196.0f));
        b6Var2.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
        if (nd6.a0) {
            layoutParams2.gravity = 5;
        }
        layoutParams2.width = -1;
        layoutParams2.height = hm.L(8.0f);
        b6Var2.setLayoutParams(layoutParams2);
        final byte b2 = 3;
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_0_2, nd6.M0(2131744888, null), false, null);
        c2.d(-328966, -328966);
        c2.setOnClickListener(new View.OnClickListener() { // from class: mi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                do4 do4Var2 = do4Var;
                switch (b3) {
                    case 0:
                        do4Var2.c0(true, true, 0.2f);
                        break;
                    case 1:
                        do4Var2.c0(true, true, 0.5f);
                        break;
                    case 2:
                        do4Var2.c0(true, true, 1.0f);
                        break;
                    case 3:
                        do4Var2.c0(true, true, 1.5f);
                        break;
                    default:
                        do4Var2.c0(true, true, 2.0f);
                        break;
                }
            }
        });
        c2.setSelectorColor(268435455);
        a8VarArr[0] = c2;
        a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_slow, nd6.M0(2131744891, null), false, null);
        c3.d(-328966, -328966);
        final byte b3 = 1;
        c3.setOnClickListener(new View.OnClickListener() { // from class: mi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                do4 do4Var2 = do4Var;
                switch (b32) {
                    case 0:
                        do4Var2.c0(true, true, 0.2f);
                        break;
                    case 1:
                        do4Var2.c0(true, true, 0.5f);
                        break;
                    case 2:
                        do4Var2.c0(true, true, 1.0f);
                        break;
                    case 3:
                        do4Var2.c0(true, true, 1.5f);
                        break;
                    default:
                        do4Var2.c0(true, true, 2.0f);
                        break;
                }
            }
        });
        c3.setSelectorColor(268435455);
        a8VarArr[1] = c3;
        a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_normal, nd6.M0(2131744892, null), false, null);
        c4.d(-328966, -328966);
        final byte b4 = 2;
        c4.setOnClickListener(new View.OnClickListener() { // from class: mi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                do4 do4Var2 = do4Var;
                switch (b32) {
                    case 0:
                        do4Var2.c0(true, true, 0.2f);
                        break;
                    case 1:
                        do4Var2.c0(true, true, 0.5f);
                        break;
                    case 2:
                        do4Var2.c0(true, true, 1.0f);
                        break;
                    case 3:
                        do4Var2.c0(true, true, 1.5f);
                        break;
                    default:
                        do4Var2.c0(true, true, 2.0f);
                        break;
                }
            }
        });
        c4.setSelectorColor(268435455);
        a8VarArr[2] = c4;
        a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_fast, nd6.M0(2131744895, null), false, null);
        c5.d(-328966, -328966);
        c5.setOnClickListener(new View.OnClickListener() { // from class: mi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                do4 do4Var2 = do4Var;
                switch (b32) {
                    case 0:
                        do4Var2.c0(true, true, 0.2f);
                        break;
                    case 1:
                        do4Var2.c0(true, true, 0.5f);
                        break;
                    case 2:
                        do4Var2.c0(true, true, 1.0f);
                        break;
                    case 3:
                        do4Var2.c0(true, true, 1.5f);
                        break;
                    default:
                        do4Var2.c0(true, true, 2.0f);
                        break;
                }
            }
        });
        c5.setSelectorColor(268435455);
        a8VarArr[3] = c5;
        a8 c6 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_superfast, nd6.M0(2131744889, null), false, null);
        c6.d(-328966, -328966);
        final byte b5 = 4;
        c6.setOnClickListener(new View.OnClickListener() { // from class: mi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                do4 do4Var2 = do4Var;
                switch (b32) {
                    case 0:
                        do4Var2.c0(true, true, 0.2f);
                        break;
                    case 1:
                        do4Var2.c0(true, true, 0.5f);
                        break;
                    case 2:
                        do4Var2.c0(true, true, 1.0f);
                        break;
                    case 3:
                        do4Var2.c0(true, true, 1.5f);
                        break;
                    default:
                        do4Var2.c0(true, true, 2.0f);
                        break;
                }
            }
        });
        c6.setSelectorColor(268435455);
        a8VarArr[4] = c6;
        x88Var.s3 = oz6Var;
        oz6Var.A0(true, lfb.B1);
        Context context2 = x88Var.getContext();
        f73 f73Var = this.d;
        a8 a8Var = new a8(0, f73Var, context2, false, false);
        x88Var.t3 = a8Var;
        a8Var.j(nd6.M0(2131744896, null), R.drawable.msg_speed, null);
        x88Var.g1(true);
        x88Var.t3.setMinimumWidth(hm.L(196.0f));
        x88Var.t3.setRightIcon(R.drawable.msg_arrowright);
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(x88Var.t3);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) x88Var.t3.getLayoutParams();
        if (nd6.a0) {
            layoutParams3.gravity = 5;
        }
        layoutParams3.width = -1;
        layoutParams3.height = hm.L(48.0f);
        x88Var.t3.setLayoutParams(layoutParams3);
        int b6 = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) x88Var.s3.b);
        a8 a8Var2 = x88Var.t3;
        a8Var2.Q = new l88(actionBarPopupWindow$ActionBarPopupWindowLayout, b6, (byte) 0);
        a8Var2.setOnClickListener(new m88(this, (byte) 2));
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        if (z) {
            j8 j8Var = new j8(brb.H8, f73Var, x88Var.getContext());
            j8Var.setTag(R.id.fit_width_tag, 1);
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, dve.o(-1, 8));
        }
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat N0;
        x88 x88Var = this.x;
        if (!x88Var.t1 || storyItem == null || (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) || (N0 = ye7.t1(x88Var.s2).N0(Long.valueOf(-x88Var.r1))) == null) {
            return;
        }
        TLRPC.ChatFull O0 = ye7.t1(x88Var.s2).O0(N0.id);
        if (O0 == null) {
            O0 = nh7.a0(x88Var.s2).F0(N0.id, true, new CountDownLatch(1), false, false, 0);
        }
        if (O0 == null || !O0.can_view_stats) {
            return;
        }
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stats, nd6.M0(2131743162, null), false, this.d).setOnClickListener(new ch((Object) this, (Object) storyItem, (Object) this.e, (Object) N0, (byte) 13));
    }
}
