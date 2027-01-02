// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class eo extends gp {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eo(String str, byte b) {
        super(str, (byte) 0);
        this.b = b;
    }

    @Override // gp
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                fo foVar = (fo) obj;
                if (foVar.e != f) {
                    foVar.e = f;
                    foVar.g.invalidate();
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
                ((fg3) obj).setClipProgress(f);
                break;
            case 5:
                ((c31) obj).setInOutOffset(f);
                break;
            case 6:
                ku1.Yd = (int) f;
                break;
            case 7:
                ((nb2) obj).setTimeAlpha(f);
                break;
            case 8:
                ((j57) obj).d = f;
                break;
            case 9:
                ((x32) obj).b(f);
                break;
            case 10:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                break;
            case 11:
                ((ct8) obj).setCrossfadeProgress(f);
                break;
            case 12:
                v29 v29Var = (v29) obj;
                v29Var.K = f;
                v29Var.c();
                v29Var.invalidateSelf();
                break;
            case 13:
                v29 v29Var2 = (v29) obj;
                v29Var2.L = f;
                v29Var2.invalidateSelf();
                break;
            case 14:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                break;
            case 15:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                break;
            case 16:
                rx9 rx9Var = (rx9) obj;
                if (rx9Var.a != f) {
                    rx9Var.a = f;
                    SecretMediaViewer secretMediaViewer = rx9Var.r;
                    secretMediaViewer.U.setAlpha(f);
                    if (!rx9Var.b) {
                        if (rx9Var.c) {
                            rx9Var.setTranslationY((1.0f - f) * pm.O(24.0f));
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
                        jof jofVar = secretMediaViewer.S;
                        if (jofVar.y != f2) {
                            jofVar.y = f2;
                            jofVar.v.invalidate();
                            break;
                        }
                    }
                }
                break;
            case 17:
                ase aseVar = (ase) obj;
                aseVar.setAnimationProgress(f);
                aseVar.invalidate();
                break;
            case 18:
                bse bseVar = (bse) obj;
                bseVar.setAnimationProgress(f);
                bseVar.invalidate();
                break;
            case 19:
                zse zseVar = (zse) obj;
                zseVar.setAnimationProgress(f);
                zseVar.invalidate();
                break;
            default:
                ((ejf) obj).D0(f);
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((fo) obj).e);
            case 1:
                return Float.valueOf(((ImageReceiver) obj).l1);
            case 2:
                return Float.valueOf(((ClippingImageView) obj).getAnimationProgress());
            case 3:
                return Float.valueOf(((PhotoViewer) obj).getAnimationValue());
            case 4:
                return Float.valueOf(((fg3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((c31) obj).inOutOffset);
            case 6:
                return Float.valueOf(ku1.Yd);
            case 7:
                return Float.valueOf(((nb2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((j57) obj).d);
            case 9:
                return Float.valueOf(((x32) obj).d);
            case 10:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 11:
                return Float.valueOf(((ct8) obj).W);
            case 12:
                return Float.valueOf(((v29) obj).K);
            case 13:
                return Float.valueOf(((v29) obj).L);
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 15:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 16:
                return Float.valueOf(((rx9) obj).a);
            case 17:
                return Float.valueOf(((ase) obj).s);
            case 18:
                return Float.valueOf(((bse) obj).h);
            case 19:
                return Float.valueOf(((zse) obj).f);
            default:
                return Float.valueOf(((ejf) obj).x1);
        }
    }
}
