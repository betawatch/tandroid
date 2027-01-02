// default package

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cm extends ClickableSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public cm(bf[] bfVarArr, Context context, String str) {
        this.a = (byte) 2;
        this.b = bfVarArr;
        this.d = context;
        this.c = str;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                pj0 pj0Var = (pj0) this.b;
                if (pj0Var != null) {
                    pj0Var.run();
                }
                i4h.u(a.b, (String) this.c);
                break;
            case 1:
                ((ik5) this.b).a((hy) this.c, (tse) this.d);
                break;
            case 2:
                bf bfVar = ((bf[]) this.b)[0];
                if (bfVar != null) {
                    bfVar.dismiss();
                }
                i4h.u((Context) this.d, "https://t.me/" + ((String) this.c));
                break;
            default:
                wad wadVar = (wad) this.b;
                boolean z = wadVar.editable;
                ProfileActivity profileActivity = ((qt8) this.d).e;
                if (!z) {
                    if (profileActivity.x5 != this) {
                        profileActivity.T3(this);
                        t6e t6eVar = new t6e();
                        bzb bzbVar = new bzb();
                        bzbVar.username = wadVar.username;
                        t6eVar.collectible = bzbVar;
                        profileActivity.getConnectionsManager().bindRequestToGuid(profileActivity.getConnectionsManager().sendRequest(t6eVar, new c87(this, wadVar, (byte) 18)), profileActivity.getClassGuid());
                        break;
                    }
                } else {
                    profileActivity.T3(null);
                    String str = profileActivity.getMessagesController().S2 + "/" + ((String) this.c);
                    jlb jlbVar = profileActivity.I2;
                    if (jlbVar == null || !jlbVar.noforwards) {
                        pm.g(str);
                        profileActivity.P.j(56, 0L, null);
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setColor(eve.u0(eve.Rc, (ave) this.d));
                textPaint.setUnderlineText(false);
                break;
            case 1:
            default:
                super.updateDrawState(textPaint);
                break;
            case 2:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 3:
                textPaint.setUnderlineText(false);
                textPaint.setColor(textPaint.linkColor);
                break;
        }
    }

    public /* synthetic */ cm(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public cm(qt8 qt8Var, wad wadVar, String str) {
        this.a = (byte) 3;
        this.d = qt8Var;
        this.b = wadVar;
        this.c = str;
    }
}
