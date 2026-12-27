// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class po extends rp {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ po(String str, byte b) {
        super(str, (byte) 0);
        this.b = b;
    }

    @Override // rp
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                qo qoVar = (qo) obj;
                if (qoVar.e != f) {
                    qoVar.e = f;
                    qoVar.g.invalidate();
                    break;
                }
                break;
            case 1:
                ((ImageReceiver) obj).l1 = f;
                break;
            case 2:
                ((ClippingImageView) obj).setAnimationProgress(f);
                break;
            case 3:
                ((PhotoViewer) obj).setAnimationValue(f);
                break;
            case 4:
                ((vl3) obj).setClipProgress(f);
                break;
            case 5:
                ((u41) obj).setInOutOffset(f);
                break;
            case 6:
                rx1.Yd = (int) f;
                break;
            case 7:
                ((wf2) obj).setTimeAlpha(f);
                break;
            case 8:
                ((rh7) obj).d = f;
                break;
            case 9:
                ((n72) obj).b(f);
                break;
            case 10:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                break;
            case 11:
                ((m89) obj).setCrossfadeProgress(f);
                break;
            case 12:
                xi9 xi9Var = (xi9) obj;
                xi9Var.K = f;
                xi9Var.c();
                xi9Var.invalidateSelf();
                break;
            case 13:
                xi9 xi9Var2 = (xi9) obj;
                xi9Var2.L = f;
                xi9Var2.invalidateSelf();
                break;
            case 14:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                break;
            case 15:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                break;
            case 16:
                bga bgaVar = (bga) obj;
                if (bgaVar.a != f) {
                    bgaVar.a = f;
                    SecretMediaViewer secretMediaViewer = bgaVar.r;
                    secretMediaViewer.U.setAlpha(f);
                    if (!bgaVar.b) {
                        if (bgaVar.c) {
                            bgaVar.setTranslationY((1.0f - f) * an.O(24.0f));
                        }
                        secretMediaViewer.T.setAlpha(f);
                        break;
                    } else {
                        secretMediaViewer.U.setPivotX(r3.getWidth());
                        secretMediaViewer.U.setPivotY(r3.getHeight());
                        float f2 = 1.0f - f;
                        float f3 = 1.0f - (0.1f * f2);
                        secretMediaViewer.U.setScaleX(f3);
                        secretMediaViewer.U.setScaleY(f3);
                        ame ameVar = secretMediaViewer.S;
                        if (ameVar.y != f2) {
                            ameVar.y = f2;
                            ameVar.v.invalidate();
                            break;
                        }
                    }
                }
                break;
            case 17:
                lod lodVar = (lod) obj;
                lodVar.setAnimationProgress(f);
                lodVar.invalidate();
                break;
            case 18:
                mod modVar = (mod) obj;
                modVar.setAnimationProgress(f);
                modVar.invalidate();
                break;
            case 19:
                kpd kpdVar = (kpd) obj;
                kpdVar.setAnimationProgress(f);
                kpdVar.invalidate();
                break;
            default:
                ((xge) obj).D0(f);
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((qo) obj).e);
            case 1:
                return Float.valueOf(((ImageReceiver) obj).l1);
            case 2:
                return Float.valueOf(((ClippingImageView) obj).getAnimationProgress());
            case 3:
                return Float.valueOf(((PhotoViewer) obj).getAnimationValue());
            case 4:
                return Float.valueOf(((vl3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((u41) obj).inOutOffset);
            case 6:
                return Float.valueOf(rx1.Yd);
            case 7:
                return Float.valueOf(((wf2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((rh7) obj).d);
            case 9:
                return Float.valueOf(((n72) obj).d);
            case 10:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 11:
                return Float.valueOf(((m89) obj).W);
            case 12:
                return Float.valueOf(((xi9) obj).K);
            case 13:
                return Float.valueOf(((xi9) obj).L);
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 15:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 16:
                return Float.valueOf(((bga) obj).a);
            case 17:
                return Float.valueOf(((lod) obj).s);
            case 18:
                return Float.valueOf(((mod) obj).h);
            case 19:
                return Float.valueOf(((kpd) obj).f);
            default:
                return Float.valueOf(((xge) obj).x1);
        }
    }
}
