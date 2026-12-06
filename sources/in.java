// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class in extends ko {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ in(String str, byte b) {
        super(str, (byte) 0);
        this.b = b;
    }

    @Override // ko
    public final void b(Object obj, float f) {
        switch (this.b) {
            case 0:
                jn jnVar = (jn) obj;
                if (jnVar.e != f) {
                    jnVar.e = f;
                    jnVar.g.invalidate();
                    break;
                }
                break;
            case 1:
                ((ImageReceiver) obj).i1 = f;
                break;
            case 2:
                ((ClippingImageView) obj).setAnimationProgress(f);
                break;
            case 3:
                ((PhotoViewer) obj).setAnimationValue(f);
                break;
            case 4:
                ((sh3) obj).setClipProgress(f);
                break;
            case 5:
                ((d31) obj).setInOutOffset(f);
                break;
            case 6:
                gw1.Md = (int) f;
                break;
            case 7:
                ((qd2) obj).setTimeAlpha(f);
                break;
            case 8:
                ((g97) obj).d = f;
                break;
            case 9:
                ((v52) obj).b(f);
                break;
            case 10:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                break;
            case 11:
                ((fy8) obj).setCrossfadeProgress(f);
                break;
            case 12:
                k89 k89Var = (k89) obj;
                k89Var.H = f;
                k89Var.c();
                k89Var.invalidateSelf();
                break;
            case 13:
                k89 k89Var2 = (k89) obj;
                k89Var2.I = f;
                k89Var2.invalidateSelf();
                break;
            case 14:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                break;
            case 15:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                break;
            case 16:
                h5a h5aVar = (h5a) obj;
                if (h5aVar.a != f) {
                    h5aVar.a = f;
                    SecretMediaViewer secretMediaViewer = h5aVar.r;
                    secretMediaViewer.R.setAlpha(f);
                    if (!h5aVar.b) {
                        if (h5aVar.c) {
                            h5aVar.setTranslationY((1.0f - f) * ul.O(24.0f));
                        }
                        secretMediaViewer.Q.setAlpha(f);
                        break;
                    } else {
                        secretMediaViewer.R.setPivotX(r3.getWidth());
                        secretMediaViewer.R.setPivotY(r3.getHeight());
                        float f2 = 1.0f - f;
                        float f3 = 1.0f - (0.1f * f2);
                        secretMediaViewer.R.setScaleX(f3);
                        secretMediaViewer.R.setScaleY(f3);
                        qnc qncVar = secretMediaViewer.P;
                        if (qncVar.y != f2) {
                            qncVar.y = f2;
                            qncVar.v.invalidate();
                            break;
                        }
                    }
                }
                break;
            case 17:
                osb osbVar = (osb) obj;
                osbVar.setAnimationProgress(f);
                osbVar.invalidate();
                break;
            case 18:
                psb psbVar = (psb) obj;
                psbVar.setAnimationProgress(f);
                psbVar.invalidate();
                break;
            case 19:
                ntb ntbVar = (ntb) obj;
                ntbVar.setAnimationProgress(f);
                ntbVar.invalidate();
                break;
            default:
                ((ujc) obj).C0(f);
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((jn) obj).e);
            case 1:
                return Float.valueOf(((ImageReceiver) obj).i1);
            case 2:
                return Float.valueOf(((ClippingImageView) obj).getAnimationProgress());
            case 3:
                return Float.valueOf(((PhotoViewer) obj).getAnimationValue());
            case 4:
                return Float.valueOf(((sh3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((d31) obj).inOutOffset);
            case 6:
                return Float.valueOf(gw1.Md);
            case 7:
                return Float.valueOf(((qd2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((g97) obj).d);
            case 9:
                return Float.valueOf(((v52) obj).d);
            case 10:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 11:
                return Float.valueOf(((fy8) obj).T);
            case 12:
                return Float.valueOf(((k89) obj).H);
            case 13:
                return Float.valueOf(((k89) obj).I);
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 15:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 16:
                return Float.valueOf(((h5a) obj).a);
            case 17:
                return Float.valueOf(((osb) obj).s);
            case 18:
                return Float.valueOf(((psb) obj).h);
            case 19:
                return Float.valueOf(((ntb) obj).f);
            default:
                return Float.valueOf(((ujc) obj).u1);
        }
    }
}
