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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ra8 extends f9 {
    public boolean c;
    public final /* synthetic */ d73 d;
    public final /* synthetic */ nhb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ va8 s;
    public final /* synthetic */ boolean[] w;
    public final /* synthetic */ xa8 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra8(xa8 xa8Var, Context context, d73 d73Var, d73 d73Var2, nhb nhbVar, boolean z, boolean z2, boolean z3, Context context2, va8 va8Var, boolean[] zArr) {
        super(context, d73Var, true);
        this.x = xa8Var;
        this.d = d73Var2;
        this.e = nhbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = va8Var;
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
        wa8 wa8Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3;
        d73 d73Var2;
        d73 d73Var3;
        String M0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4;
        final ra8 ra8Var;
        d73 d73Var4;
        String str;
        int i;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5;
        d73 d73Var5;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6;
        ArrayList arrayList;
        byte b;
        dd6 dd6Var;
        TLRPC.GroupCall groupCall;
        dd6 dd6Var2;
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
        cdb cdbVar;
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
        xa8 xa8Var = this.x;
        d73 d73Var10 = xa8Var.r0;
        wa8 wa8Var2 = xa8Var.E1;
        boolean z4 = this.h;
        Context context3 = this.r;
        final nhb nhbVar = this.e;
        final d73 d73Var11 = this.d;
        if (z4 || wa8Var2.b != null) {
            TL_stories.StoryItem storyItem4 = wa8Var2.a;
            if (wa8Var2.b != null) {
                storyItem = storyItem4;
                d73Var = d73Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_cancel, ve6.M0(2131752562, null), false, d73Var11).setOnClickListener(new la8(this, (byte) 0));
            } else {
                storyItem = storyItem4;
                d73Var = d73Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (storyItem == null) {
                return;
            }
            if (!(xa8Var.s1 || xa8Var.I1.g(xa8Var.r1)) || wa8Var2.f || (storyItem2 = wa8Var2.a) == null) {
                wa8Var = wa8Var2;
            } else {
                HashSet hashSet = storyItem2.albums != null ? new HashSet(storyItem2.albums) : new HashSet();
                ix5 ix5Var = new ix5(actionBarPopupWindow$ActionBarPopupWindowLayout2, d73Var);
                ix5Var.b(R.drawable.ic_ab_back, ve6.M0(2131753741, null), new jx2(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 1), false);
                ix5Var.k();
                wa8Var = wa8Var2;
                sab A = xa8Var.getStoriesController().A(xa8Var.r1, true);
                sab A2 = xa8Var.I1.A(xa8Var.r1, false);
                boolean z5 = A2 != null && A2.a();
                d73 d73Var12 = d73Var;
                d73Var = d73Var12;
                ix5.e(ix5Var, A, hashSet, z5, new pa8(this, d73Var, storyItem2, (byte) 0), new wu0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) d73Var12, (byte) 15));
                int b3 = actionBarPopupWindow$ActionBarPopupWindowLayout2.b(ix5Var.G);
                a8 a8Var = new a8(0, d73Var, xa8Var.getContext(), false, false);
                xa8Var.u3 = a8Var;
                a8Var.j(ve6.M0(2131744454, null), R.drawable.menu_album_add, null);
                a8 a8Var2 = xa8Var.u3;
                a8Var2.Q = new ka8(actionBarPopupWindow$ActionBarPopupWindowLayout2, b3, (byte) 1);
                a8Var2.setOnClickListener(new la8(this, (byte) 15));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(xa8Var.u3);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.c = true;
                j8 j8Var = new j8(ctb.H8, d73Var, xa8Var.getContext());
                j8Var.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(j8Var, uxe.o(-1, 8));
            }
            byte b4 = 13;
            if (xa8Var.s1) {
                boolean isEmpty = storyItem.privacy.isEmpty();
                int i6 = xa8Var.s2;
                web webVar = isEmpty ? new web(3, i6, new ArrayList()) : new web(i6, storyItem.privacy);
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                d73Var2 = d73Var;
                a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_view_file, ve6.M0(2131742428, null), false, d73Var2);
                c.setSubtext(webVar.toString());
                c.setOnClickListener(new az4(this, webVar, storyItem, b4));
                c.setItemHeight(56);
            } else {
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                d73Var2 = d73Var;
            }
            r(actionBarPopupWindow$ActionBarPopupWindowLayout3, false);
            if (xa8Var.s1 || this.f) {
                j8 j8Var2 = new j8(ctb.H8, d73Var2, xa8Var.getContext());
                j8Var2.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout3.a(j8Var2, uxe.o(-1, 8));
            }
            if (!xa8Var.S2 && !wa8Var.f && ((xa8Var.A0() || fg7.s1(xa8Var.s2).k5()) && this.n)) {
                a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_edit, ve6.M0(xa8Var.A0() ? 2131751245 : 2131751177, null), false, d73Var2);
                xa8Var.i1 = c2;
                d73 d73Var13 = d73Var2;
                d73Var2 = d73Var13;
                c2.setOnClickListener(new mh(this, d73Var13, this.r, nhbVar, this.s, (byte) 12));
                if (xa8Var.I1.L(xa8Var.r1) && wa8Var.e && !vja.b()) {
                    xa8Var.i1.setAlpha(0.5f);
                }
            }
            TL_stories.StoryItem storyItem5 = wa8Var.a;
            if (storyItem5 == null || !wa8Var.e || wa8Var.f || !(storyItem5.pinned || xa8Var.B0())) {
                d73Var3 = d73Var2;
            } else {
                d73Var3 = d73Var2;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_cover_stories, ve6.M0(2131744320, null), false, d73Var2).setOnClickListener(new mh(this, this.r, storyItem, nhbVar, this.s, (byte) 13));
            }
            if ((xa8Var.s1 || (xa8Var.t1 && fg7.s1(xa8Var.s2).O1().g(storyItem.dialogId))) && !wa8Var.f) {
                boolean z6 = storyItem.pinned;
                boolean z7 = !z6;
                if (xa8Var.s1) {
                    if (z6) {
                        str = null;
                        i = 2131754122;
                    } else {
                        i = 2131745629;
                        str = null;
                    }
                    M0 = ve6.M0(i, str);
                } else {
                    M0 = ve6.M0(!z6 ? 2131745630 : 2131746031, null);
                }
                d73 d73Var14 = d73Var3;
                a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !z6 ? R.drawable.msg_save_story : R.drawable.menu_unsave_story, M0, false, d73Var14);
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                k83 k83Var = new k83(this, storyItem, z7, d73Var14, (byte) 4);
                ra8Var = this;
                d73Var4 = d73Var14;
                c3.setOnClickListener(k83Var);
            } else {
                ra8Var = this;
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                d73Var4 = d73Var3;
            }
            ra8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout4, storyItem);
            if (xa8Var.S2 || wa8Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                d73Var5 = d73Var4;
            } else {
                if (wa8Var.e) {
                    i3 = 2131745628;
                    str3 = null;
                } else {
                    str3 = null;
                    i3 = 2131745659;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                d73Var5 = d73Var4;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_gallery, ve6.M0(i3, str3), false, d73Var5).setOnClickListener(new la8(ra8Var, (byte) 11));
            }
            if (!fg7.s1(xa8Var.s2).M3() && !wa8Var.f && !xa8Var.t1) {
                xa8Var.s0(actionBarPopupWindow$ActionBarPopupWindowLayout5);
            }
            if (xa8Var.t1 && xa8Var.K2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_link, ve6.M0(2131751719, null), false, d73Var5).setOnClickListener(new la8(ra8Var, (byte) 12));
            }
            if (xa8Var.K2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, ve6.M0(2131752955, null), false, d73Var5).setOnClickListener(new la8(ra8Var, b4));
            }
            TL_stories.StoryItem storyItem6 = wa8Var.a;
            if (storyItem6 != null) {
                TLRPC.MessageMedia messageMedia2 = storyItem6.media;
                if ((messageMedia2 instanceof TLRPC.TL_messageMediaVideoStream) && (dd6Var2 = dd6.N) != null && dd6Var2.i(((TLRPC.TL_messageMediaVideoStream) messageMedia2).call)) {
                    dd6 dd6Var3 = dd6.N;
                    boolean z8 = dd6Var3 != null && dd6Var3.r();
                    if (z8) {
                        str2 = null;
                        M02 = ve6.M0(2131743496, null);
                        i2 = R.drawable.msg_voice_unmuted;
                    } else {
                        str2 = null;
                        M02 = ve6.M0(2131748060, null);
                        i2 = R.drawable.msg_voice_muted;
                    }
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i2, M02, false, d73Var5).setOnClickListener(new v6((byte) 6, ra8Var, z8));
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_camera_retake, ve6.M0(2131754747, str2), false, d73Var5).setOnClickListener(new la8(ra8Var, (byte) 14));
                }
            }
            if (wa8Var.f) {
                final byte b5 = 0;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, ve6.M0(2131746941, null), false, d73Var5).setOnClickListener(new View.OnClickListener(ra8Var) { // from class: ma8
                    public final /* synthetic */ ra8 b;

                    {
                        this.b = ra8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b5;
                        nhb nhbVar2 = nhbVar;
                        ra8 ra8Var2 = this.b;
                        switch (b6) {
                            case 0:
                                ra8 ra8Var3 = ra8Var2.x.j1;
                                if (ra8Var3 != null) {
                                    ra8Var3.a();
                                }
                                nhbVar2.S();
                                break;
                            default:
                                ra8 ra8Var4 = ra8Var2.x.j1;
                                if (ra8Var4 != null) {
                                    ra8Var4.a();
                                }
                                nhbVar2.S();
                                break;
                        }
                    }
                });
            }
            if (wa8Var.f && (xa8Var.r1 == bgc.h(xa8Var.s2).e() || ae2.w(14, fg7.s1(xa8Var.s2).M0(Long.valueOf(-xa8Var.r1))) || ((dd6Var = nhbVar.B0) != null && wa8Var.i(dd6Var.j()) && (groupCall = nhbVar.B0.s) != null && groupCall.creator))) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_settings_old, ve6.M0(2131748536, null), false, d73Var5).setOnClickListener(new na8(ra8Var, d73Var5, nhbVar, (byte) 0));
            }
            if (wa8Var.f) {
                a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_remove, ve6.M0(2131748566, null), false, d73Var5);
                int i7 = ctb.q7;
                c4.h(0.12f, i7);
                c4.d(d73Var5.i(i7), d73Var5.i(i7));
                c4.setOnClickListener(new na8(ra8Var, d73Var5, nhbVar, (byte) 1));
            }
            if (!wa8Var.f) {
                if (!xa8Var.s1) {
                    dbb O1 = fg7.s1(xa8Var.s2).O1();
                    TL_stories.StoryItem storyItem7 = wa8Var.a;
                    int i8 = O1.a;
                    if (storyItem7 != null) {
                        if (storyItem7.dialogId != bgc.h(i8).e()) {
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
                a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, R.drawable.msg_delete, ve6.M0(2131751555, null), false, d73Var5);
                int i9 = ctb.q7;
                c5.h(0.12f, i9);
                c5.d(d73Var5.i(i9), d73Var5.i(i9));
                b = 1;
                c5.setOnClickListener(new la8(ra8Var, b));
                r22 = (wa8Var != null || (storyItem3 = wa8Var.a) == null || (messageMedia = storyItem3.media) == null || (!a87.V2(messageMedia.document) && ((photo = wa8Var.a.media.photo) == null || !photo.has_stickers))) ? 0 : b;
                if (wa8Var == null) {
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList4 = new ArrayList();
                    TL_stories.StoryItem storyItem8 = wa8Var.a;
                    if (storyItem8 != null && storyItem8.media_areas != null) {
                        for (int i10 = 0; i10 < wa8Var.a.media_areas.size(); i10++) {
                            TL_stories.MediaArea mediaArea2 = wa8Var.a.media_areas.get(i10);
                            if (mediaArea2 instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                                TLRPC.Reaction reaction = mediaArea2.reaction;
                                if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                                    TLRPC.Document e = vl.e(xa8Var.s2, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
                                    if (e != null && (i12 = a87.i1(e)) != null && !hashSet2.contains(Long.valueOf(i12.id))) {
                                        hashSet2.add(Long.valueOf(i12.id));
                                        arrayList4.add(i12);
                                    }
                                }
                            }
                        }
                    }
                    TL_stories.StoryItem storyItem9 = wa8Var.a;
                    if (storyItem9 == null || (arrayList3 = storyItem9.entities) == null || arrayList3.isEmpty()) {
                        cbb cbbVar = wa8Var.b;
                        if (cbbVar != null && (cdbVar = cbbVar.c) != null) {
                            if (cdbVar.T0 != null) {
                                for (int i11 = 0; i11 < wa8Var.b.c.T0.size(); i11++) {
                                    qjc qjcVar = (qjc) wa8Var.b.c.T0.get(i11);
                                    if (qjcVar.a == 4 && (mediaArea = qjcVar.N) != null) {
                                        TLRPC.Reaction reaction2 = mediaArea.reaction;
                                        if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                            TLRPC.Document e2 = vl.e(xa8Var.s2, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id);
                                            if (e2 != null && (i1 = a87.i1(e2)) != null && !hashSet2.contains(Long.valueOf(i1.id))) {
                                                hashSet2.add(Long.valueOf(i1.id));
                                                arrayList4.add(i1);
                                            }
                                        }
                                    }
                                }
                            }
                            CharSequence charSequence = wa8Var.b.c.C0;
                            if ((charSequence instanceof Spanned) && (gmVarArr = (gm[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), gm.class)) != null) {
                                int i13 = 0;
                                while (i13 < gmVarArr.length) {
                                    gm gmVar = gmVarArr[i13];
                                    TLRPC.Document document = gmVar.document;
                                    if (document == null) {
                                        d73Var7 = d73Var5;
                                        document = vl.e(xa8Var.s2, gmVar.documentId);
                                    } else {
                                        d73Var7 = d73Var5;
                                    }
                                    if (document == null) {
                                        context2 = context3;
                                    } else {
                                        TLRPC.InputStickerSet i14 = a87.i1(document);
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
                        for (int i15 = 0; i15 < wa8Var.a.entities.size(); i15++) {
                            TLRPC.MessageEntity messageEntity = wa8Var.a.entities.get(i15);
                            if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                TLRPC.Document document2 = tL_messageEntityCustomEmoji.document;
                                if (document2 == null) {
                                    document2 = vl.e(xa8Var.s2, tL_messageEntityCustomEmoji.document_id);
                                }
                                if (document2 != null) {
                                    TLRPC.InputStickerSet i16 = a87.i1(document2);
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
                    j8 j8Var3 = new j8(ctb.H8, d73Var15, context);
                    j8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(j8Var3, uxe.o(-1, 8));
                    TLRPC.MessageMedia messageMedia3 = wa8Var.a.media;
                    tLObject = messageMedia3.document;
                    if (tLObject == null) {
                        tLObject = messageMedia3.photo;
                    }
                    ucb ucbVar = new ucb(ra8Var.r, xa8Var.s2, tLObject, wa8Var.a, r22, arrayList2, d73Var15);
                    ucbVar.setOnClickListener(new xy5(ra8Var, ucbVar, (byte) 19));
                    ucbVar.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(ucbVar, uxe.o(-1, -2));
                }
                return;
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        } else {
            r(actionBarPopupWindow$ActionBarPopupWindowLayout, true);
            final String p = ot7.p(xa8Var.r1, 0L, false);
            boolean c0 = NotificationsCustomSettingsActivity.c0(xa8Var.s2, xa8Var.r1);
            long j2 = xa8Var.r1;
            int i17 = xa8Var.s2;
            if (j2 > 0) {
                ?? X12 = fg7.s1(i17).X1(Long.valueOf(xa8Var.r1));
                chat = X12;
                M03 = null;
                user = X12;
            } else {
                M03 = fg7.s1(i17).M0(Long.valueOf(-xa8Var.r1));
                chat = M03;
                user = null;
            }
            String trim = user == null ? M03 == null ? "" : M03.title : ogc.k(user, true).trim();
            int indexOf = trim.indexOf(" ");
            if (indexOf > 0) {
                trim = trim.substring(0, indexOf);
            }
            final String str5 = trim;
            if (ogc.C(xa8Var.r1) || xa8Var.A0()) {
                b2 = 5;
                d73Var8 = d73Var11;
                ra8Var = this;
            } else {
                if (c0) {
                    chat2 = M03;
                    j = 0;
                    a8 c6 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_mute, ve6.M0(2131747582, null), false, d73Var11);
                    final byte b6 = 0;
                    user2 = user;
                    z = false;
                    final TLRPC.Chat chat3 = chat;
                    View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: oa8
                        public final /* synthetic */ ra8 b;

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
                            ra8 ra8Var2 = this.b;
                            switch (b7) {
                                case 0:
                                    xa8 xa8Var2 = ra8Var2.x;
                                    fg7.s1(xa8Var2.s2).X3.edit().putBoolean("stories_" + str7, false).apply();
                                    ot7.n(xa8Var2.s2).c0(xa8Var2.r1, 0L, true);
                                    h31 V = new p31(xa8Var2.S0, d73Var16).V(Arrays.asList(tLObject2), gl.T2(ve6.a0("NotificationsStoryMutedHint", null, 2131747581, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    ra8 ra8Var3 = xa8Var2.j1;
                                    if (ra8Var3 != null) {
                                        ra8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    xa8 xa8Var3 = ra8Var2.x;
                                    fg7.s1(xa8Var3.s2).X3.edit().putBoolean("stories_" + str7, true).apply();
                                    ot7.n(xa8Var3.s2).c0(xa8Var3.r1, 0L, true);
                                    h31 V2 = new p31(xa8Var3.S0, d73Var16).V(Arrays.asList(tLObject2), gl.T2(ve6.a0("NotificationsStoryUnmutedHint", null, 2131747578, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    ra8 ra8Var4 = xa8Var3.j1;
                                    if (ra8Var4 != null) {
                                        ra8Var4.a();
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
                    a8 c7 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unmute, ve6.M0(2131747579, null), false, d73Var11);
                    final byte b7 = 1;
                    View.OnClickListener onClickListener2 = new View.OnClickListener(this) { // from class: oa8
                        public final /* synthetic */ ra8 b;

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
                            ra8 ra8Var2 = this.b;
                            switch (b72) {
                                case 0:
                                    xa8 xa8Var2 = ra8Var2.x;
                                    fg7.s1(xa8Var2.s2).X3.edit().putBoolean("stories_" + str7, false).apply();
                                    ot7.n(xa8Var2.s2).c0(xa8Var2.r1, 0L, true);
                                    h31 V = new p31(xa8Var2.S0, d73Var16).V(Arrays.asList(tLObject2), gl.T2(ve6.a0("NotificationsStoryMutedHint", null, 2131747581, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    ra8 ra8Var3 = xa8Var2.j1;
                                    if (ra8Var3 != null) {
                                        ra8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    xa8 xa8Var3 = ra8Var2.x;
                                    fg7.s1(xa8Var3.s2).X3.edit().putBoolean("stories_" + str7, true).apply();
                                    ot7.n(xa8Var3.s2).c0(xa8Var3.r1, 0L, true);
                                    h31 V2 = new p31(xa8Var3.S0, d73Var16).V(Arrays.asList(tLObject2), gl.T2(ve6.a0("NotificationsStoryUnmutedHint", null, 2131747578, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    ra8 ra8Var4 = xa8Var3.j1;
                                    if (ra8Var4 != null) {
                                        ra8Var4.a();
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
                ov6.d0(xa8Var.s2).P0(true);
                boolean z11 = (user2 == null || user2.contact || !ov6.d0(xa8Var.s2).I(xa8Var.r1)) ? z : true;
                if (xa8Var.r1 > j) {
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
                    ra8Var = this;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, ve6.M0(2131744397, null), false, d73Var8).setOnClickListener(new la8(ra8Var, (byte) 3));
                } else {
                    ra8Var = this;
                    if (z2) {
                        if (z3) {
                            b2 = 5;
                            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unarchive, ve6.M0(2131743561, null), false, d73Var8).setOnClickListener(new la8(ra8Var, b2));
                        } else {
                            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_archive, ve6.M0(2131754138, null), false, d73Var8).setOnClickListener(new la8(ra8Var, (byte) 4));
                        }
                    }
                }
                b2 = 5;
            }
            if (wa8Var2.f) {
                d73Var9 = d73Var8;
                final byte b8 = 1;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, ve6.M0(2131746941, null), false, d73Var8).setOnClickListener(new View.OnClickListener(ra8Var) { // from class: ma8
                    public final /* synthetic */ ra8 b;

                    {
                        this.b = ra8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b62 = b8;
                        nhb nhbVar2 = nhbVar;
                        ra8 ra8Var2 = this.b;
                        switch (b62) {
                            case 0:
                                ra8 ra8Var3 = ra8Var2.x.j1;
                                if (ra8Var3 != null) {
                                    ra8Var3.a();
                                }
                                nhbVar2.S();
                                break;
                            default:
                                ra8 ra8Var4 = ra8Var2.x.j1;
                                if (ra8Var4 != null) {
                                    ra8Var4.a();
                                }
                                nhbVar2.S();
                                break;
                        }
                    }
                });
            } else {
                d73Var9 = d73Var8;
            }
            if (fg7.s1(xa8Var.s2).M3() || !wa8Var2.e) {
                i4 = R.drawable.msg_gallery_locked2;
            } else {
                boolean z12 = fg7.s1(xa8Var.s2).R3;
                int i18 = 2131744155;
                if (bgc.h(xa8Var.s2).p()) {
                    if (z12) {
                        i5 = R.drawable.menu_quality_sd;
                        i18 = 2131744158;
                    } else {
                        i5 = R.drawable.menu_quality_hd;
                    }
                    String M05 = ve6.M0(i18, null);
                    i4 = R.drawable.msg_gallery_locked2;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, M05, false, d73Var10).setOnClickListener(new v6(b2, xa8Var, z12));
                } else {
                    i4 = R.drawable.msg_gallery_locked2;
                    Drawable drawable = xa8Var.getContext().getDrawable(i4);
                    drawable.setColorFilter(new PorterDuffColorFilter(yn2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                    l98 l98Var = new l98(xa8Var.getContext().getDrawable(R.drawable.menu_quality_hd2), drawable, (byte) 1);
                    int M = gl.M(24.0f);
                    int M2 = gl.M(24.0f);
                    l98Var.e = M;
                    l98Var.f = M2;
                    int M3 = gl.M(1.0f);
                    int i19 = -gl.M(2.0f);
                    l98Var.s = M3;
                    l98Var.w = i19;
                    a8 c8 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_quality_hd, ve6.M0(2131744155, null), false, d73Var10);
                    c8.setOnClickListener(new e98(xa8Var, (byte) 11));
                    c8.setIcon(l98Var);
                }
            }
            if (xa8Var.S2 || !xa8Var.I2 || wa8Var2.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                d73Var5 = d73Var9;
            } else {
                if (bgc.h(xa8Var.s2).p()) {
                    d73Var5 = d73Var9;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_gallery, ve6.M0(2131745649, null), false, d73Var5).setOnClickListener(new la8(ra8Var, (byte) 6));
                } else {
                    d73Var5 = d73Var9;
                    if (!fg7.s1(xa8Var.s2).M3()) {
                        Drawable drawable2 = context3.getDrawable(i4);
                        drawable2.setColorFilter(new PorterDuffColorFilter(yn2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        l98 l98Var2 = new l98(context3.getDrawable(R.drawable.msg_gallery_locked1), drawable2, (byte) 2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        a8 c9 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_gallery, ve6.M0(2131745649, null), false, d73Var5);
                        c9.setIcon(l98Var2);
                        c9.setOnClickListener(new az4(ra8Var, c9, nhbVar, (byte) 14));
                    }
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (!fg7.s1(xa8Var.s2).M3() && !xa8Var.t1) {
                xa8Var.s0(actionBarPopupWindow$ActionBarPopupWindowLayout7);
            }
            if (xa8Var.K2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_link2, ve6.M0(2131751719, null), false, d73Var5).setOnClickListener(new la8(ra8Var, (byte) 7));
            }
            if (xa8Var.K2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, ve6.M0(2131752955, null), false, d73Var5).setOnClickListener(new la8(ra8Var, (byte) 8));
            }
            TL_stories.StoryItem storyItem10 = wa8Var2.a;
            if (storyItem10 != null) {
                if (storyItem10.translated && TextUtils.equals(storyItem10.translatedLng, u8c.B0())) {
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_translate, ve6.M0(2131749050, null), false, d73Var5).setOnClickListener(new la8(ra8Var, (byte) 9));
                } else {
                    dac dacVar = fg7.s1(xa8Var.s2).j4;
                    TL_stories.StoryItem storyItem11 = wa8Var2.a;
                    dacVar.getClass();
                    if (storyItem11 != null && !TextUtils.isEmpty(storyItem11.caption) && !zw3.d(storyItem11.caption) && ((storyItem11.detectedLng == null && storyItem11.translatedText != null && TextUtils.equals(storyItem11.translatedLng, u8c.B0())) || ((str4 = storyItem11.detectedLng) != null && !dacVar.v(str4)))) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_translate, ve6.M0(2131743603, null), false, d73Var5).setOnClickListener(new la8(ra8Var, (byte) 10));
                        ra8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, wa8Var2.a);
                        if (!xa8Var.S2 && !ogc.C(xa8Var.r1) && !xa8Var.A0()) {
                            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, ve6.M0(2131745949, null), false, d73Var5).setOnClickListener(new na8(ra8Var, nhbVar, d73Var5));
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        wa8Var = wa8Var2;
                    }
                }
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            ra8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, wa8Var2.a);
            if (!xa8Var.S2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, ve6.M0(2131745949, null), false, d73Var5).setOnClickListener(new na8(ra8Var, nhbVar, d73Var5));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            wa8Var = wa8Var2;
        }
        b = 1;
        arrayList = null;
        if (wa8Var != null) {
        }
        if (wa8Var == null) {
        }
        if (arrayList2 == null) {
        }
        if (r22 == 0) {
        }
        d73 d73Var152 = d73Var6;
        j8 j8Var32 = new j8(ctb.H8, d73Var152, context);
        j8Var32.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(j8Var32, uxe.o(-1, 8));
        TLRPC.MessageMedia messageMedia32 = wa8Var.a.media;
        tLObject = messageMedia32.document;
        if (tLObject == null) {
        }
        ucb ucbVar2 = new ucb(ra8Var.r, xa8Var.s2, tLObject, wa8Var.a, r22, arrayList2, d73Var152);
        ucbVar2.setOnClickListener(new xy5(ra8Var, ucbVar2, (byte) 19));
        ucbVar2.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(ucbVar2, uxe.o(-1, -2));
    }

    @Override // f9
    public final void k() {
        if (!this.c && !this.w[0]) {
            gl.d3(new ha8(this, (byte) 3));
        }
        xa8 xa8Var = this.x;
        xa8Var.j1 = null;
        xa8Var.i1 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        wa8 wa8Var;
        boolean z2 = this.f;
        xa8 xa8Var = this.x;
        if (!z2 || ((wa8Var = xa8Var.E1) != null && wa8Var.b != null)) {
            xa8Var.s3 = null;
            xa8Var.t3 = null;
            return;
        }
        Context context = xa8Var.getContext();
        wn8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
        final byte b = 0;
        final ap4 ap4Var = new ap4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 17);
        v07 v07Var = new v07((byte) 22);
        a8[] a8VarArr = new a8[5];
        v07Var.d = a8VarArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
        v07Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, ve6.M0(2131753741, null), false, null);
        c.setOnClickListener(new h70(swipeBack, (byte) 3));
        c.d(-328966, -328966);
        c.setSelectorColor(268435455);
        View b6Var = new b6(context, (byte) 8);
        b6Var.setMinimumWidth(gl.M(196.0f));
        b6Var.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
        if (ve6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = gl.M(8.0f);
        b6Var.setLayoutParams(layoutParams);
        v7 v7Var = new v7(context, null);
        v07Var.c = v7Var;
        v7Var.setMinimumWidth(gl.M(196.0f));
        v7Var.setDrawShadow(false);
        v7Var.setBackgroundColor(-14540254);
        v7Var.setTextColor(-1);
        v7Var.setOnValueChange(new o92(ap4Var, (byte) 6));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(v7Var, uxe.o(-1, 44));
        View b6Var2 = new b6(context, (byte) 9);
        b6Var2.setMinimumWidth(gl.M(196.0f));
        b6Var2.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
        if (ve6.a0) {
            layoutParams2.gravity = 5;
        }
        layoutParams2.width = -1;
        layoutParams2.height = gl.M(8.0f);
        b6Var2.setLayoutParams(layoutParams2);
        final byte b2 = 3;
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_0_2, ve6.M0(2131744912, null), false, null);
        c2.d(-328966, -328966);
        c2.setOnClickListener(new View.OnClickListener() { // from class: hi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                ap4 ap4Var2 = ap4Var;
                switch (b3) {
                    case 0:
                        ap4Var2.c0(true, true, 0.2f);
                        break;
                    case 1:
                        ap4Var2.c0(true, true, 0.5f);
                        break;
                    case 2:
                        ap4Var2.c0(true, true, 1.0f);
                        break;
                    case 3:
                        ap4Var2.c0(true, true, 1.5f);
                        break;
                    default:
                        ap4Var2.c0(true, true, 2.0f);
                        break;
                }
            }
        });
        c2.setSelectorColor(268435455);
        a8VarArr[0] = c2;
        a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_slow, ve6.M0(2131744915, null), false, null);
        c3.d(-328966, -328966);
        final byte b3 = 1;
        c3.setOnClickListener(new View.OnClickListener() { // from class: hi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                ap4 ap4Var2 = ap4Var;
                switch (b32) {
                    case 0:
                        ap4Var2.c0(true, true, 0.2f);
                        break;
                    case 1:
                        ap4Var2.c0(true, true, 0.5f);
                        break;
                    case 2:
                        ap4Var2.c0(true, true, 1.0f);
                        break;
                    case 3:
                        ap4Var2.c0(true, true, 1.5f);
                        break;
                    default:
                        ap4Var2.c0(true, true, 2.0f);
                        break;
                }
            }
        });
        c3.setSelectorColor(268435455);
        a8VarArr[1] = c3;
        a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_normal, ve6.M0(2131744916, null), false, null);
        c4.d(-328966, -328966);
        final byte b4 = 2;
        c4.setOnClickListener(new View.OnClickListener() { // from class: hi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                ap4 ap4Var2 = ap4Var;
                switch (b32) {
                    case 0:
                        ap4Var2.c0(true, true, 0.2f);
                        break;
                    case 1:
                        ap4Var2.c0(true, true, 0.5f);
                        break;
                    case 2:
                        ap4Var2.c0(true, true, 1.0f);
                        break;
                    case 3:
                        ap4Var2.c0(true, true, 1.5f);
                        break;
                    default:
                        ap4Var2.c0(true, true, 2.0f);
                        break;
                }
            }
        });
        c4.setSelectorColor(268435455);
        a8VarArr[2] = c4;
        a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_fast, ve6.M0(2131744919, null), false, null);
        c5.d(-328966, -328966);
        c5.setOnClickListener(new View.OnClickListener() { // from class: hi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                ap4 ap4Var2 = ap4Var;
                switch (b32) {
                    case 0:
                        ap4Var2.c0(true, true, 0.2f);
                        break;
                    case 1:
                        ap4Var2.c0(true, true, 0.5f);
                        break;
                    case 2:
                        ap4Var2.c0(true, true, 1.0f);
                        break;
                    case 3:
                        ap4Var2.c0(true, true, 1.5f);
                        break;
                    default:
                        ap4Var2.c0(true, true, 2.0f);
                        break;
                }
            }
        });
        c5.setSelectorColor(268435455);
        a8VarArr[3] = c5;
        a8 c6 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_superfast, ve6.M0(2131744913, null), false, null);
        c6.d(-328966, -328966);
        final byte b5 = 4;
        c6.setOnClickListener(new View.OnClickListener() { // from class: hi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                ap4 ap4Var2 = ap4Var;
                switch (b32) {
                    case 0:
                        ap4Var2.c0(true, true, 0.2f);
                        break;
                    case 1:
                        ap4Var2.c0(true, true, 0.5f);
                        break;
                    case 2:
                        ap4Var2.c0(true, true, 1.0f);
                        break;
                    case 3:
                        ap4Var2.c0(true, true, 1.5f);
                        break;
                    default:
                        ap4Var2.c0(true, true, 2.0f);
                        break;
                }
            }
        });
        c6.setSelectorColor(268435455);
        a8VarArr[4] = c6;
        xa8Var.s3 = v07Var;
        v07Var.E0(true, nhb.B1);
        Context context2 = xa8Var.getContext();
        d73 d73Var = this.d;
        a8 a8Var = new a8(0, d73Var, context2, false, false);
        xa8Var.t3 = a8Var;
        a8Var.j(ve6.M0(2131744920, null), R.drawable.msg_speed, null);
        xa8Var.g1(true);
        xa8Var.t3.setMinimumWidth(gl.M(196.0f));
        xa8Var.t3.setRightIcon(R.drawable.msg_arrowright);
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(xa8Var.t3);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) xa8Var.t3.getLayoutParams();
        if (ve6.a0) {
            layoutParams3.gravity = 5;
        }
        layoutParams3.width = -1;
        layoutParams3.height = gl.M(48.0f);
        xa8Var.t3.setLayoutParams(layoutParams3);
        int b6 = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) xa8Var.s3.b);
        a8 a8Var2 = xa8Var.t3;
        a8Var2.Q = new ka8(actionBarPopupWindow$ActionBarPopupWindowLayout, b6, (byte) 0);
        a8Var2.setOnClickListener(new la8(this, (byte) 2));
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        if (z) {
            j8 j8Var = new j8(ctb.H8, d73Var, xa8Var.getContext());
            j8Var.setTag(R.id.fit_width_tag, 1);
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, uxe.o(-1, 8));
        }
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat M0;
        xa8 xa8Var = this.x;
        if (!xa8Var.t1 || storyItem == null || (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) || (M0 = fg7.s1(xa8Var.s2).M0(Long.valueOf(-xa8Var.r1))) == null) {
            return;
        }
        TLRPC.ChatFull N0 = fg7.s1(xa8Var.s2).N0(M0.id);
        if (N0 == null) {
            N0 = vi7.a0(xa8Var.s2).F0(M0.id, true, new CountDownLatch(1), false, false, 0);
        }
        if (N0 == null || !N0.can_view_stats) {
            return;
        }
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stats, ve6.M0(2131743186, null), false, this.d).setOnClickListener(new bg((Object) this, (Object) storyItem, (Object) this.e, (Object) M0, (byte) 13));
    }
}
