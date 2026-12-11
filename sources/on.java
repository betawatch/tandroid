// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class on extends ro {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ on(String str, byte b) {
        super(str, (byte) 0);
        this.b = b;
    }

    @Override // ro
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                pn pnVar = (pn) obj;
                if (pnVar.e != f) {
                    pnVar.e = f;
                    pnVar.g.invalidate();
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
                ((xh3) obj).setClipProgress(f);
                break;
            case 5:
                ((i31) obj).setInOutOffset(f);
                break;
            case 6:
                hw1.Qd = (int) f;
                break;
            case 7:
                ((td2) obj).setTimeAlpha(f);
                break;
            case 8:
                ((y97) obj).d = f;
                break;
            case 9:
                ((v52) obj).b(f);
                break;
            case 10:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                break;
            case 11:
                ((cz8) obj).setCrossfadeProgress(f);
                break;
            case 12:
                g99 g99Var = (g99) obj;
                g99Var.H = f;
                g99Var.c();
                g99Var.invalidateSelf();
                break;
            case 13:
                g99 g99Var2 = (g99) obj;
                g99Var2.I = f;
                g99Var2.invalidateSelf();
                break;
            case 14:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                break;
            case 15:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                break;
            case 16:
                t5a t5aVar = (t5a) obj;
                if (t5aVar.a != f) {
                    t5aVar.a = f;
                    SecretMediaViewer secretMediaViewer = t5aVar.r;
                    secretMediaViewer.R.setAlpha(f);
                    if (!t5aVar.b) {
                        if (t5aVar.c) {
                            t5aVar.setTranslationY((1.0f - f) * am.O(24.0f));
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
                        boc bocVar = secretMediaViewer.P;
                        if (bocVar.y != f2) {
                            bocVar.y = f2;
                            bocVar.v.invalidate();
                            break;
                        }
                    }
                }
                break;
            case 17:
                ftb ftbVar = (ftb) obj;
                ftbVar.setAnimationProgress(f);
                ftbVar.invalidate();
                break;
            case 18:
                gtb gtbVar = (gtb) obj;
                gtbVar.setAnimationProgress(f);
                gtbVar.invalidate();
                break;
            case 19:
                eub eubVar = (eub) obj;
                eubVar.setAnimationProgress(f);
                eubVar.invalidate();
                break;
            default:
                ((ekc) obj).C0(f);
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((pn) obj).e);
            case 1:
                return Float.valueOf(((ImageReceiver) obj).i1);
            case 2:
                return Float.valueOf(((ClippingImageView) obj).getAnimationProgress());
            case 3:
                return Float.valueOf(((PhotoViewer) obj).getAnimationValue());
            case 4:
                return Float.valueOf(((xh3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((i31) obj).inOutOffset);
            case 6:
                return Float.valueOf(hw1.Qd);
            case 7:
                return Float.valueOf(((td2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((y97) obj).d);
            case 9:
                return Float.valueOf(((v52) obj).d);
            case 10:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 11:
                return Float.valueOf(((cz8) obj).T);
            case 12:
                return Float.valueOf(((g99) obj).H);
            case 13:
                return Float.valueOf(((g99) obj).I);
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 15:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 16:
                return Float.valueOf(((t5a) obj).a);
            case 17:
                return Float.valueOf(((ftb) obj).s);
            case 18:
                return Float.valueOf(((gtb) obj).h);
            case 19:
                return Float.valueOf(((eub) obj).f);
            default:
                return Float.valueOf(((ekc) obj).u1);
        }
    }
}
