// default package

import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n22 {
    public final e a;
    public final TLRPC.Chat b;
    public final int c;
    public FrameLayout d;
    public k22 e;
    public LinearLayout f;
    public TextView g;
    public ImageView h;
    public l22 i;
    public TLRPC.ChatFull j;
    public int k;
    public int l = -1;
    public m22 m;

    public n22(e eVar, TLRPC.Chat chat) {
        this.a = eVar;
        this.b = chat;
        this.c = eVar.getCurrentAccount();
    }

    public final void a(boolean z, boolean z2) {
        if (z != (this.d.getVisibility() == 0)) {
            if (z) {
                int i = this.l;
                e eVar = this.a;
                TLRPC.Chat chat = this.b;
                if (i == -1 && chat != null) {
                    wp7 messagesController = eVar.getMessagesController();
                    long j = chat.id;
                    i = messagesController.d4.getInt("chatPendingRequests" + j, 0);
                    this.l = i;
                }
                if (this.k == i) {
                    return;
                }
                if (i != 0 && chat != null) {
                    eVar.getMessagesController().Y4(0, chat.id);
                }
            }
            m22 m22Var = this.m;
            if (m22Var != null) {
                m22Var.f(z, z2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final FrameLayout b() {
        if (this.d == null) {
            e eVar = this.a;
            FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
            this.d = frameLayout;
            final byte b = 0;
            frameLayout.setBackground(fqd.L0(false));
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: j22
                public final /* synthetic */ n22 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    n22 n22Var = this.b;
                    switch (b2) {
                        case 0:
                            e eVar2 = n22Var.a;
                            l22 l22Var = n22Var.i;
                            if (l22Var == null) {
                                l22Var = new l22(n22Var, eVar2, n22Var.b.id);
                                n22Var.i = l22Var;
                            }
                            eVar2.showDialog(l22Var);
                            break;
                        default:
                            n22Var.a.getMessagesController().Y4(n22Var.k, n22Var.b.id);
                            n22Var.l = n22Var.k;
                            n22Var.a(false, true);
                            break;
                    }
                }
            });
            LinearLayout linearLayout = new LinearLayout(eVar.getParentActivity());
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            this.d.addView(this.f, hyg.d(-1, -1.0f, 48, 0.0f, 0.0f, 100.0f, 0.0f));
            k22 k22Var = new k22(0 == true ? 1 : 0, eVar.getParentActivity(), 0 == true ? 1 : 0);
            this.e = k22Var;
            k22Var.setAvatarsTextSize(an.M(18.0f));
            af0 af0Var = this.e.a;
            for (int i = 0; i < af0Var.c.length; i++) {
                af0Var.j(0, 0, null);
            }
            this.f.addView(this.e, hyg.d(-2, -1.0f, 48, 8.0f, 0.0f, 10.0f, 0.0f));
            TextView textView = new TextView(eVar.getParentActivity());
            this.g = textView;
            textView.setEllipsize(TextUtils.TruncateAt.END);
            this.g.setGravity(16);
            this.g.setSingleLine();
            this.g.setText((CharSequence) null);
            hrd.X(this.g, fqd.Qe, eVar.getResourceProvider());
            this.g.setTypeface(an.o());
            this.f.addView(this.g, hyg.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
            this.h = new ImageView(eVar.getParentActivity());
            int i2 = fqd.r7;
            int themedColor = eVar.getThemedColor(i2);
            final byte b2 = 1;
            f3a d0 = fqd.d0(436207615 & themedColor, 1, an.M(14.0f));
            int i3 = themedColor >>> 24;
            ImageView imageView = this.h;
            if (i3 == 255) {
                hrd.R(imageView, d0, null, hrd.g(i2, 25), eVar.getResourceProvider());
            } else {
                imageView.setBackground(d0);
            }
            hrd.s(this.h, fqd.Oe, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            this.h.setContentDescription(oo6.M0(2131751964, null));
            this.h.setImageResource(R.drawable.miniplayer_close);
            this.h.setScaleType(ImageView.ScaleType.CENTER);
            this.h.setOnClickListener(new View.OnClickListener(this) { // from class: j22
                public final /* synthetic */ n22 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b2;
                    n22 n22Var = this.b;
                    switch (b22) {
                        case 0:
                            e eVar2 = n22Var.a;
                            l22 l22Var = n22Var.i;
                            if (l22Var == null) {
                                l22Var = new l22(n22Var, eVar2, n22Var.b.id);
                                n22Var.i = l22Var;
                            }
                            eVar2.showDialog(l22Var);
                            break;
                        default:
                            n22Var.a.getMessagesController().Y4(n22Var.k, n22Var.b.id);
                            n22Var.l = n22Var.k;
                            n22Var.a(false, true);
                            break;
                    }
                }
            });
            this.d.addView(this.h, hyg.d(36, -1.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
            TLRPC.ChatFull chatFull = this.j;
            if (chatFull != null) {
                c(chatFull.requests_pending, chatFull.recent_requesters, false);
            }
        }
        return this.d;
    }

    public final void c(int i, List list, boolean z) {
        if (this.d != null) {
            e eVar = this.a;
            if (i <= 0) {
                TLRPC.Chat chat = this.b;
                if (chat != null) {
                    eVar.getMessagesController().Y4(0, chat.id);
                    this.l = 0;
                }
                a(false, z);
                this.k = 0;
                return;
            }
            if (this.k != i) {
                this.k = i;
                this.g.setText(oo6.G(i, "JoinUsersRequests", new Object[0]));
                a(true, z);
                if (list == null || list.isEmpty()) {
                    return;
                }
                int min = Math.min(3, list.size());
                for (int i2 = 0; i2 < min; i2++) {
                    TLRPC.User b2 = eVar.getMessagesController().b2((Long) list.get(i2));
                    if (b2 != null) {
                        this.e.b(i2, this.c, b2);
                    }
                }
                this.e.setCount(min);
                this.e.a(true);
            }
        }
    }
}
